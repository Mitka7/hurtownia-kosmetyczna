package pl.hurtownia.produkt;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST API katalogu produktów.
 * @author nvirek
 */
@RestController
@RequestMapping("/api/produkty")
@RequiredArgsConstructor
public class ProduktController {

    private final ProduktService produktService;

    @GetMapping
    public List<Produkt> pobierzProdukty(@RequestParam(required = false) Kategoria kategoria) {
        return produktService.znajdzAktywne(kategoria);
    }

    @GetMapping("/{id}")
    public Produkt pobierzProdukt(@PathVariable Long id) {
        return produktService.znajdzPoId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Produkt dodajProdukt(@Valid @RequestBody Produkt produkt) {
        return produktService.dodaj(produkt);
    }

    @PutMapping("/{id}")
    public Produkt zmienProdukt(@PathVariable Long id, @Valid @RequestBody Produkt produkt) {
        return produktService.zmien(id, produkt);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void wycofajProdukt(@PathVariable Long id) {
        produktService.wycofaj(id);
    }
}
