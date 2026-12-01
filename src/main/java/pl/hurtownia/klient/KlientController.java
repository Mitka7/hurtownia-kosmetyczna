package pl.hurtownia.klient;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST API klientów hurtowni.
 * @author Mitka7
 */
@RestController
@RequestMapping("/api/klienci")
@RequiredArgsConstructor
public class KlientController {

    private final KlientService klientService;

    @GetMapping
    public List<Klient> pobierzKlientow() {
        return klientService.znajdzAktywnych();
    }

    @GetMapping("/{id}")
    public Klient pobierzKlienta(@PathVariable Long id) {
        return klientService.znajdzPoId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Klient dodajKlienta(@Valid @RequestBody Klient klient) {
        return klientService.dodaj(klient);
    }

    @PutMapping("/{id}")
    public Klient zmienKlienta(@PathVariable Long id, @Valid @RequestBody Klient klient) {
        return klientService.zmien(id, klient);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void dezaktywujKlienta(@PathVariable Long id) {
        klientService.dezaktywuj(id);
    }
}
