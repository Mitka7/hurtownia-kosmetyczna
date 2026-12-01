package pl.hurtownia.produkt;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import pl.hurtownia.bledy.BladAplikacji;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testy jednostkowe zmniejszania stanu produktu w magazynie.
 * @author nvirek
 */
class ProduktTest {

    @Test
    void podanyStan10_wtedyWydanie3Sztuk_toStan7() {
        // podane
        Produkt krem = ProduktyTestowe.utworzProdukt("KR-001", "45.99", 10);

        // wtedy
        krem.zmniejszStan(3);

        // to
        assertEquals(7, krem.getStan());
    }

    @Test
    void podanyStan2_wtedyWydanie5Sztuk_toBlad409() {
        // podane
        Produkt krem = ProduktyTestowe.utworzProdukt("KR-001", "45.99", 2);

        // wtedy
        BladAplikacji blad = assertThrows(BladAplikacji.class, () -> krem.zmniejszStan(5));

        // to
        assertEquals(HttpStatus.CONFLICT, blad.getStatusCode());
    }
}
