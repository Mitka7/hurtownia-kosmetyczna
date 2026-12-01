package pl.hurtownia.klient;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Test integracyjny API klientów: walidacja danych przy dodawaniu klienta.
 * @author Mitka7
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class KlientControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void podanyNiepoprawnyNip_wtedyDodanieKlienta_toStatus400() throws Exception {
        // podane
        String klient = """
                {"nazwaFirmy": "Spa Relax", "nip": "1234", "email": "spa@relax.pl", "rabatProcent": 0}
                """;

        // wtedy / to
        mockMvc.perform(post("/api/klienci").contentType(MediaType.APPLICATION_JSON).content(klient))
                .andExpect(status().isBadRequest());
    }
}
