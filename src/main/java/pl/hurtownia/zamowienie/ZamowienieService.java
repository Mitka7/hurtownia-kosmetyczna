package pl.hurtownia.zamowienie;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.hurtownia.bledy.BladAplikacji;
import pl.hurtownia.klient.Klient;
import pl.hurtownia.klient.KlientService;
import pl.hurtownia.produkt.Produkt;
import pl.hurtownia.produkt.ProduktService;

import java.util.List;

/**
 * Składanie zamówień przez klientów hurtowni.
 * @author nvirek
 */
@Service
@Transactional
@RequiredArgsConstructor
public class ZamowienieService {

    private final ZamowienieRepository zamowienieRepository;
    private final KlientService klientService;
    private final ProduktService produktService;

    @Transactional(readOnly = true)
    public List<Zamowienie> znajdzWszystkie() {
        return zamowienieRepository.findAll();
    }

    /**
     * @throws BladAplikacji 404, gdy zamówienie o tym id nie istnieje
     */
    @Transactional(readOnly = true)
    public Zamowienie znajdzPoId(Long id) {
        return zamowienieRepository.findById(id)
                .orElseThrow(() -> BladAplikacji.nieZnaleziono("Nie znaleziono zamówienia o id " + id));
    }

    /**
     * Zmniejsza stan produktu i zapisuje zamówienie. Wszystko dzieje się w jednej transakcji,
     * więc przy błędzie stan produktu zostaje bez zmian.
     *
     * @throws BladAplikacji 404, gdy klient albo produkt nie istnieje; 409, gdy klient jest
     *                       nieaktywny, produkt wycofany albo w magazynie jest za mało towaru
     */
    public Zamowienie zloz(NoweZamowienie dane) {
        Klient klient = klientService.znajdzPoId(dane.klientId());
        klient.sprawdzCzyAktywny();
        Produkt produkt = produktService.znajdzPoId(dane.produktId());
        produkt.sprawdzCzyWOfercie();
        produkt.zmniejszStan(dane.ilosc());
        return zamowienieRepository.save(new Zamowienie(klient, produkt, dane.ilosc()));
    }
}
