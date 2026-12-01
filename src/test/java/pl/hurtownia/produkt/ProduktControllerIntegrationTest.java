package pl.hurtownia.produkt;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Test integracyjny API produktów: żądanie HTTP -> kontroler -> serwis -> baza H2.
 * @author nvirek
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ProduktControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProduktRepository produktRepository;

    @Test
    void podanyProduktZeStanem5_wtedyEdycjaProduktu_toNowyStanWBazie() throws Exception {
        // podane
        Produkt krem = produktRepository.save(ProduktyTestowe.utworzProdukt("KR-101", "45.99", 5));
        String noweDane = """
                {"kod": "KR-101", "nazwa": "Krem nawilżający", "kategoria": "TWARZ", "cena": 45.99, "stan": 30}
                """;

        // wtedy
        mockMvc.perform(put("/api/produkty/{id}", krem.getId())
                        .contentType(MediaType.APPLICATION_JSON).content(noweDane))
                .andExpect(status().isOk());

        // to
        assertEquals(30, produktRepository.findById(krem.getId()).orElseThrow().getStan());
    }
}
