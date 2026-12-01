package pl.hurtownia.zamowienie;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import pl.hurtownia.klient.Klient;
import pl.hurtownia.klient.KlientRepository;
import pl.hurtownia.produkt.Produkt;
import pl.hurtownia.produkt.ProduktRepository;
import pl.hurtownia.produkt.ProduktyTestowe;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Testy integracyjne składania zamówień: żądanie HTTP -> kontroler -> serwis -> baza H2.
 * @author nvirek
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ZamowienieIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProduktRepository produktRepository;

    @Autowired
    private KlientRepository klientRepository;

    @Test
    void podanyProduktZeStanem10_wtedyZamowienie3Sztuk_toStan7WBazie() throws Exception {
        // podane
        Klient klient = zapiszKlienta();
        Produkt krem = produktRepository.save(ProduktyTestowe.utworzProdukt("KR-301", "45.99", 10));

        // wtedy
        mockMvc.perform(post("/api/zamowienia").contentType(MediaType.APPLICATION_JSON)
                        .content(noweZamowienie(klient.getId(), krem.getId(), 3)))
                .andExpect(status().isCreated());

        // to
        assertEquals(7, produktRepository.findById(krem.getId()).orElseThrow().getStan());
    }

    @Test
    void podanyProduktZeStanem2_wtedyZamowienie5Sztuk_toStatus409IStanBezZmian() throws Exception {
        // podane
        Klient klient = zapiszKlienta();
        Produkt krem = produktRepository.save(ProduktyTestowe.utworzProdukt("KR-302", "45.99", 2));

        // wtedy
        mockMvc.perform(post("/api/zamowienia").contentType(MediaType.APPLICATION_JSON)
                        .content(noweZamowienie(klient.getId(), krem.getId(), 5)))
                .andExpect(status().isConflict());

        // to
        assertEquals(2, produktRepository.findById(krem.getId()).orElseThrow().getStan());
    }

    private Klient zapiszKlienta() {
        Klient klient = new Klient();
        klient.setNazwaFirmy("Drogeria Róża");
        klient.setNip("123-456-78-90");
        return klientRepository.save(klient);
    }

    private String noweZamowienie(Long klientId, Long produktId, int ilosc) {
        return """
                {"klientId": %d, "produktId": %d, "ilosc": %d}
                """.formatted(klientId, produktId, ilosc);
    }
}
