package pl.hurtownia.dostawa;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

/**
 * Dane przesyłane przy przyjmowaniu dostawy.
 * @author Mitka7
 */
public record NowaDostawa(
        @NotNull(message = "produkt jest wymagany")
        Long produktId,
        @Positive(message = "ilość musi być większa od zera")
        int ilosc,
        @NotNull(message = "cena zakupu jest wymagana")
        @Positive(message = "cena zakupu musi być większa od zera")
        BigDecimal cenaZakupu,
        @NotBlank(message = "dostawca jest wymagany")
        String dostawca) {
}
