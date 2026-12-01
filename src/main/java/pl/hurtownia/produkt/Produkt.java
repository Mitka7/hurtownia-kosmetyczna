package pl.hurtownia.produkt;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import pl.hurtownia.bledy.BladAplikacji;

import java.math.BigDecimal;

/**
 * Produkt z katalogu hurtowni razem z aktualnym stanem w magazynie.
 * Pola id i aktywny są tylko do odczytu w API.
 * @author nvirek
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
public class Produkt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @Column(unique = true, nullable = false)
    @NotBlank(message = "kod jest wymagany")
    @Pattern(regexp = "[A-Z]{2}-\\d{3}", message = "kod musi mieć format AA-000")
    private String kod;

    @NotBlank(message = "nazwa jest wymagana")
    private String nazwa;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "kategoria jest wymagana")
    private Kategoria kategoria;

    @NotNull(message = "cena jest wymagana")
    @Positive(message = "cena musi być większa od zera")
    private BigDecimal cena;

    @PositiveOrZero(message = "stan nie może być ujemny")
    private int stan;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private boolean aktywny = true;

    /** Przepisuje dane, które użytkownik może edytować (bez id i aktywności). */
    public void zmienDane(Produkt dane) {
        this.kod = dane.kod;
        this.nazwa = dane.nazwa;
        this.kategoria = dane.kategoria;
        this.cena = dane.cena;
        this.stan = dane.stan;
    }

    /**
     * @throws BladAplikacji 409, gdy produkt jest wycofany z oferty
     */
    public void sprawdzCzyWOfercie() {
        if (!aktywny) {
            throw BladAplikacji.konflikt("Produkt " + kod + " jest wycofany z oferty");
        }
    }

    public void zwiekszStan(int ilosc) {
        stan += ilosc;
    }

    /**
     * @throws BladAplikacji 409, gdy w magazynie jest mniej sztuk, niż trzeba wydać
     */
    public void zmniejszStan(int ilosc) {
        if (ilosc > stan) {
            throw BladAplikacji.konflikt("Za mało towaru " + kod + ": w magazynie jest " + stan + " szt.");
        }
        stan -= ilosc;
    }
}
