package pl.hurtownia.klient;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import pl.hurtownia.bledy.BladAplikacji;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Klient hurtowni, np. drogeria albo salon kosmetyczny, z własnym rabatem.
 * @author Mitka7
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
public class Klient {

    private static final BigDecimal STO_PROCENT = BigDecimal.valueOf(100);

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @NotBlank(message = "nazwa firmy jest wymagana")
    private String nazwaFirmy;

    @NotBlank(message = "NIP jest wymagany")
    @Pattern(regexp = "\\d{3}-\\d{3}-\\d{2}-\\d{2}", message = "NIP musi mieć format 000-000-00-00")
    private String nip;

    @Email(message = "niepoprawny adres e-mail")
    private String email;

    @PositiveOrZero(message = "rabat klienta nie może być ujemny")
    @Max(value = 20, message = "rabat klienta może wynosić najwyżej 20%")
    private int rabatProcent;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private boolean aktywny = true;

    public void zmienDane(Klient dane) {
        this.nazwaFirmy = dane.nazwaFirmy;
        this.nip = dane.nip;
        this.email = dane.email;
        this.rabatProcent = dane.rabatProcent;
    }

    /**
     * @return kwota pomniejszona o rabat klienta, zaokrąglona do groszy
     */
    public BigDecimal policzCenePoRabacie(BigDecimal kwota) {
        BigDecimal procentDoZaplaty = STO_PROCENT.subtract(BigDecimal.valueOf(rabatProcent));
        return kwota.multiply(procentDoZaplaty).divide(STO_PROCENT, 2, RoundingMode.HALF_UP);
    }

    /**
     * @throws BladAplikacji 409, gdy klient jest nieaktywny i nie może składać zamówień
     */
    public void sprawdzCzyAktywny() {
        if (!aktywny) {
            throw BladAplikacji.konflikt("Klient " + nazwaFirmy + " jest nieaktywny");
        }
    }
}
