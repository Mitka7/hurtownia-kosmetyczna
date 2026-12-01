package pl.hurtownia.bledy;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

/**
 * Wyjątek, który przerywa obsługę żądania i odsyła użytkownikowi odpowiedź
 * z kodem błędu i komunikatem, np. 404 "Nie znaleziono produktu o id 5".
 * Dziedziczy po ResponseStatusException, więc Spring sam tworzy tę odpowiedź.
 * @author Mitka7
 */
public class BladAplikacji extends ResponseStatusException {

    private BladAplikacji(HttpStatus status, String komunikat) {
        super(status, komunikat);
    }

    /** Szukany obiekt nie istnieje (404). */
    public static BladAplikacji nieZnaleziono(String komunikat) {
        return new BladAplikacji(HttpStatus.NOT_FOUND, komunikat);
    }

    /** Konflikt z istniejącymi danymi, np. zajęty kod produktu (409). */
    public static BladAplikacji konflikt(String komunikat) {
        return new BladAplikacji(HttpStatus.CONFLICT, komunikat);
    }
}
