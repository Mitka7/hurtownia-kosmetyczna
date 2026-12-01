package pl.hurtownia.klient;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.hurtownia.bledy.BladAplikacji;

import java.util.List;

/**
 * Zarządzanie klientami hurtowni.
 * @author Mitka7
 */
@Service
@Transactional
@RequiredArgsConstructor
public class KlientService {

    private final KlientRepository klientRepository;

    @Transactional(readOnly = true)
    public List<Klient> znajdzAktywnych() {
        return klientRepository.findByAktywnyTrue();
    }

    /**
     * @throws BladAplikacji 404, gdy klient o tym id nie istnieje
     */
    @Transactional(readOnly = true)
    public Klient znajdzPoId(Long id) {
        return klientRepository.findById(id)
                .orElseThrow(() -> BladAplikacji.nieZnaleziono("Nie znaleziono klienta o id " + id));
    }

    public Klient dodaj(Klient dane) {
        Klient klient = new Klient();
        klient.zmienDane(dane);
        return klientRepository.save(klient);
    }

    public Klient zmien(Long id, Klient dane) {
        Klient klient = znajdzPoId(id);
        klient.zmienDane(dane);
        return klient;
    }

    /**
     * Oznacza klienta jako nieaktywnego. Klient zostaje w bazie, bo wskazują na niego
     * stare zamówienia, ale nie pojawia się na liście i nie może składać zamówień.
     */
    public void dezaktywuj(Long id) {
        znajdzPoId(id).setAktywny(false);
    }
}
