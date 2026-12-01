package pl.hurtownia.klient;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test jednostkowy liczenia ceny z rabatem klienta.
 * @author Mitka7
 */
class KlientTest {

    @Test
    void podanyKlientZRabatem10_wtedyLiczenieCenyZa100Zl_toCena90Zl() {
        // podane
        Klient klient = new Klient();
        klient.setRabatProcent(10);

        // wtedy
        BigDecimal cena = klient.policzCenePoRabacie(new BigDecimal("100.00"));

        // to
        assertEquals(new BigDecimal("90.00"), cena);
    }
}
