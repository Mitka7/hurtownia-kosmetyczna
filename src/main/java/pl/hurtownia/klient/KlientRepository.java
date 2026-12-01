package pl.hurtownia.klient;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Dostęp do klientów w bazie danych.
 * @author Mitka7
 */
public interface KlientRepository extends JpaRepository<Klient, Long> {

    List<Klient> findByAktywnyTrue();
}
