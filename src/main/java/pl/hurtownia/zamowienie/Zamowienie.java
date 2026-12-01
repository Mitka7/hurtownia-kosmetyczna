package pl.hurtownia.zamowienie;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import pl.hurtownia.klient.Klient;
import pl.hurtownia.produkt.Produkt;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Zamówienie jednego produktu przez klienta. Wartość jest liczona z rabatem klienta
 * i zapisana w bazie, więc późniejsza zmiana ceny albo rabatu jej nie zmienia.
 * @author nvirek
 */
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Zamowienie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Klient klient;

    @ManyToOne(optional = false)
    private Produkt produkt;

    private int ilosc;
    private LocalDate dataZamowienia;
    private BigDecimal wartosc;

    public Zamowienie(Klient klient, Produkt produkt, int ilosc) {
        this.klient = klient;
        this.produkt = produkt;
        this.ilosc = ilosc;
        this.dataZamowienia = LocalDate.now();
        BigDecimal wartoscBezRabatu = produkt.getCena().multiply(BigDecimal.valueOf(ilosc));
        this.wartosc = klient.policzCenePoRabacie(wartoscBezRabatu);
    }
}
