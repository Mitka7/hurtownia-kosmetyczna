package pl.hurtownia.dostawa;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST API dostaw.
 * @author Mitka7
 */
@RestController
@RequestMapping("/api/dostawy")
@RequiredArgsConstructor
public class DostawaController {

    private final DostawaService dostawaService;

    @GetMapping
    public List<Dostawa> pobierzDostawy() {
        return dostawaService.znajdzWszystkie();
    }

    @GetMapping("/{id}")
    public Dostawa pobierzDostawe(@PathVariable Long id) {
        return dostawaService.znajdzPoId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Dostawa przyjmijDostawe(@Valid @RequestBody NowaDostawa dane) {
        return dostawaService.przyjmij(dane);
    }
}
