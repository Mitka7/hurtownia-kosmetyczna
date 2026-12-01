package pl.hurtownia.dostawa;

import org.junit.jupiter.api.Test;
import pl.hurtownia.produkt.Produkt;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Testy jednostkowe kosztu transportu dostawy.
 * @author Mitka7
 */
class DostawaTest {

    @Test
    void podaneDziesiecSztukPo30Zl_wtedyPrzyjecieDostawy_toTransport25Zl() {
        // podane
        BigDecimal cenaZakupu = new BigDecimal("30.00");

        // wtedy
        Dostawa dostawa = new Dostawa(new Produkt(), 10, cenaZakupu, "Ziaja");

        // to
        assertEquals(new BigDecimal("25.00"), dostawa.getKosztTransportu());
    }

    @Test
    void podaneDziesiecSztukPo60Zl_wtedyPrzyjecieDostawy_toDarmowyTransport() {
        // podane
        BigDecimal cenaZakupu = new BigDecimal("60.00");

        // wtedy
        Dostawa dostawa = new Dostawa(new Produkt(), 10, cenaZakupu, "Ziaja");

        // to
        assertEquals(BigDecimal.ZERO, dostawa.getKosztTransportu());
    }
}
