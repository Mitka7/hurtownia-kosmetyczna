package pl.hurtownia.produkt;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.hurtownia.bledy.BladAplikacji;

import java.util.List;

/**
 * Katalog produktów i stany magazynowe.
 * @author nvirek
 */
@Service
@Transactional
@RequiredArgsConstructor
public class ProduktService {

    private final ProduktRepository produktRepository;

    /**
     * @param kategoria kategoria albo null, aby pobrać wszystkie produkty
     */
    @Transactional(readOnly = true)
    public List<Produkt> znajdzAktywne(Kategoria kategoria) {
        if (kategoria == null) {
            return produktRepository.findByAktywnyTrue();
        }
        return produktRepository.findByKategoriaAndAktywnyTrue(kategoria);
    }

    /**
     * @throws BladAplikacji 404, gdy produkt o tym id nie istnieje
     */
    @Transactional(readOnly = true)
    public Produkt znajdzPoId(Long id) {
        return produktRepository.findById(id)
                .orElseThrow(() -> BladAplikacji.nieZnaleziono("Nie znaleziono produktu o id " + id));
    }

    /**
     * Dodaje nowy produkt do katalogu.
     *
     * @throws BladAplikacji 409, gdy produkt o tym kodzie już istnieje
     */
    public Produkt dodaj(Produkt dane) {
        sprawdzCzyKodJestWolny(dane.getKod());
        Produkt produkt = new Produkt();
        produkt.zmienDane(dane);
        return produktRepository.save(produkt);
    }

    /**
     * Zmienia dane produktu razem ze stanem magazynowym.
     *
     * @throws BladAplikacji 409, gdy nowy kod ma już inny produkt
     */
    public Produkt zmien(Long id, Produkt dane) {
        Produkt produkt = znajdzPoId(id);
        if (!produkt.getKod().equals(dane.getKod())) {
            sprawdzCzyKodJestWolny(dane.getKod());
        }
        produkt.zmienDane(dane);
        return produkt;
    }

    /**
     * Wycofuje produkt z oferty. Produkt zostaje w bazie, bo wskazują na niego stare
     * zamówienia i dostawy, ale nie pojawia się na liście i nie można go zamówić.
     */
    public void wycofaj(Long id) {
        znajdzPoId(id).setAktywny(false);
    }

    private void sprawdzCzyKodJestWolny(String kod) {
        if (produktRepository.existsByKod(kod)) {
            throw BladAplikacji.konflikt("Produkt o kodzie " + kod + " już istnieje");
        }
    }
}
