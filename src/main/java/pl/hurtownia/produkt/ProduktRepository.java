package pl.hurtownia.produkt;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Dostęp do produktów w bazie danych.
 * @author nvirek
 */
public interface ProduktRepository extends JpaRepository<Produkt, Long> {

    List<Produkt> findByAktywnyTrue();

    List<Produkt> findByKategoriaAndAktywnyTrue(Kategoria kategoria);

    boolean existsByKod(String kod);
}
