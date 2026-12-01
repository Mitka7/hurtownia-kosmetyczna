package pl.hurtownia.zamowienie;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Dane przesyłane przy składaniu zamówienia.
 * @author nvirek
 */
public record NoweZamowienie(
        @NotNull(message = "klient jest wymagany")
        Long klientId,
        @NotNull(message = "produkt jest wymagany")
        Long produktId,
        @Positive(message = "ilość musi być większa od zera")
        int ilosc) {
}
