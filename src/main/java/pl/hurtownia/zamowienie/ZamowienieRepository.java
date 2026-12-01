package pl.hurtownia.zamowienie;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Dostęp do zamówień w bazie danych.
 * @author nvirek
 */
public interface ZamowienieRepository extends JpaRepository<Zamowienie, Long> {
}
