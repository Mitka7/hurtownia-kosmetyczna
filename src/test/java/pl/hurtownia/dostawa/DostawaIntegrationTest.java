package pl.hurtownia.dostawa;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import pl.hurtownia.produkt.Produkt;
import pl.hurtownia.produkt.ProduktRepository;
import pl.hurtownia.produkt.ProduktyTestowe;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Testy integracyjne przyjmowania dostaw: żądanie HTTP -> kontroler -> serwis -> baza H2.
 * @author Mitka7
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class DostawaIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProduktRepository produktRepository;

    @Test
    void podanyProduktZeStanem5_wtedyDostawa10Sztuk_toStan15WBazie() throws Exception {
        // podane
        Produkt krem = produktRepository.save(ProduktyTestowe.utworzProdukt("KR-201", "45.99", 5));

        // wtedy
        mockMvc.perform(post("/api/dostawy").contentType(MediaType.APPLICATION_JSON)
                        .content(nowaDostawa(krem.getId(), 10)))
                .andExpect(status().isCreated());

        // to
        assertEquals(15, produktRepository.findById(krem.getId()).orElseThrow().getStan());
    }

    @Test
    void podanyProduktZeStanem995_wtedyDostawa10Sztuk_toStatus409IStanBezZmian() throws Exception {
        // podane
        Produkt krem = produktRepository.save(ProduktyTestowe.utworzProdukt("KR-202", "45.99", 995));

        // wtedy
        mockMvc.perform(post("/api/dostawy").contentType(MediaType.APPLICATION_JSON)
                        .content(nowaDostawa(krem.getId(), 10)))
                .andExpect(status().isConflict());

        // to
        assertEquals(995, produktRepository.findById(krem.getId()).orElseThrow().getStan());
    }

    private String nowaDostawa(Long produktId, int ilosc) {
        return """
                {"produktId": %d, "ilosc": %d, "cenaZakupu": 20.00, "dostawca": "Ziaja"}
                """.formatted(produktId, ilosc);
    }
}
