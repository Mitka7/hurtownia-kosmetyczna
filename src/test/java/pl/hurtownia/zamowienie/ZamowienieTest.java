package pl.hurtownia.zamowienie;

import org.junit.jupiter.api.Test;
import pl.hurtownia.klient.Klient;
import pl.hurtownia.produkt.Produkt;
import pl.hurtownia.produkt.ProduktyTestowe;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test jednostkowy liczenia wartości zamówienia z rabatem klienta.
 * @author nvirek
 */
class ZamowienieTest {

    @Test
    void podaneDwieSztukiPo50ZlIRabat10_wtedyZlozenieZamowienia_toWartosc90Zl() {
        // podane
        Produkt krem = ProduktyTestowe.utworzProdukt("KR-001", "50.00", 10);
        Klient klient = new Klient();
        klient.setRabatProcent(10);

        // wtedy
        Zamowienie zamowienie = new Zamowienie(klient, krem, 2);

        // to
        assertEquals(new BigDecimal("90.00"), zamowienie.getWartosc());
    }
}
