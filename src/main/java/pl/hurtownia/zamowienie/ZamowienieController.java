package pl.hurtownia.zamowienie;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST API zamówień.
 * @author nvirek
 */
@RestController
@RequestMapping("/api/zamowienia")
@RequiredArgsConstructor
public class ZamowienieController {

    private final ZamowienieService zamowienieService;

    @GetMapping
    public List<Zamowienie> pobierzZamowienia() {
        return zamowienieService.znajdzWszystkie();
    }

    @GetMapping("/{id}")
    public Zamowienie pobierzZamowienie(@PathVariable Long id) {
        return zamowienieService.znajdzPoId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Zamowienie zlozZamowienie(@Valid @RequestBody NoweZamowienie dane) {
        return zamowienieService.zloz(dane);
    }
}
