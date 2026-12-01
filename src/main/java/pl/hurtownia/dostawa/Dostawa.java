package pl.hurtownia.dostawa;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import pl.hurtownia.produkt.Produkt;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Dostawa jednego produktu od dostawcy. Wartość towaru i koszt transportu są liczone
 * przy przyjęciu i zapisane w bazie, więc późniejsza zmiana cen ich nie zmienia.
 * @author Mitka7
 */
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Dostawa {

    /** Od tej wartości towaru transport jest darmowy. */
    private static final BigDecimal PROG_DARMOWEGO_TRANSPORTU = new BigDecimal("500.00");
    private static final BigDecimal KOSZT_TRANSPORTU = new BigDecimal("25.00");

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Produkt produkt;

    private int ilosc;
    private BigDecimal cenaZakupu;
    private String dostawca;
    private LocalDate dataDostawy;
    private BigDecimal wartoscTowaru;
    private BigDecimal kosztTransportu;

    public Dostawa(Produkt produkt, int ilosc, BigDecimal cenaZakupu, String dostawca) {
        this.produkt = produkt;
        this.ilosc = ilosc;
        this.cenaZakupu = cenaZakupu;
        this.dostawca = dostawca;
        this.dataDostawy = LocalDate.now();
        this.wartoscTowaru = cenaZakupu.multiply(BigDecimal.valueOf(ilosc));
        this.kosztTransportu = policzKosztTransportu();
    }

    private BigDecimal policzKosztTransportu() {
        if (wartoscTowaru.compareTo(PROG_DARMOWEGO_TRANSPORTU) >= 0) {
            return BigDecimal.ZERO;
        }
        return KOSZT_TRANSPORTU;
    }
}
