package pl.hurtownia.dostawa;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.hurtownia.bledy.BladAplikacji;
import pl.hurtownia.produkt.Produkt;
import pl.hurtownia.produkt.ProduktService;

import java.util.List;

/**
 * Przyjmowanie dostaw towaru do magazynu.
 * @author Mitka7
 */
@Service
@Transactional
@RequiredArgsConstructor
public class DostawaService {

    /** Tyle sztuk jednego produktu mieści magazyn. */
    private static final int MAKSYMALNY_STAN = 1000;

    private final DostawaRepository dostawaRepository;
    private final ProduktService produktService;

    @Transactional(readOnly = true)
    public List<Dostawa> znajdzWszystkie() {
        return dostawaRepository.findAll();
    }

    /**
     * @throws BladAplikacji 404, gdy dostawa o tym id nie istnieje
     */
    @Transactional(readOnly = true)
    public Dostawa znajdzPoId(Long id) {
        return dostawaRepository.findById(id)
                .orElseThrow(() -> BladAplikacji.nieZnaleziono("Nie znaleziono dostawy o id " + id));
    }

    /**
     * Zwiększa stan produktu i zapisuje dostawę. Wszystko dzieje się w jednej transakcji,
     * więc przy błędzie stan produktu zostaje bez zmian.
     *
     * @throws BladAplikacji 404, gdy produkt nie istnieje; 409, gdy produkt jest wycofany
     *                       albo w magazynie zabrakłoby miejsca
     */
    public Dostawa przyjmij(NowaDostawa dane) {
        Produkt produkt = produktService.znajdzPoId(dane.produktId());
        produkt.sprawdzCzyWOfercie();
        sprawdzMiejsceWMagazynie(produkt, dane.ilosc());
        produkt.zwiekszStan(dane.ilosc());
        return dostawaRepository.save(new Dostawa(produkt, dane.ilosc(), dane.cenaZakupu(), dane.dostawca()));
    }

    private void sprawdzMiejsceWMagazynie(Produkt produkt, int ilosc) {
        if (produkt.getStan() + ilosc > MAKSYMALNY_STAN) {
            throw BladAplikacji.konflikt("Brak miejsca w magazynie na produkt " + produkt.getKod());
        }
    }
}
