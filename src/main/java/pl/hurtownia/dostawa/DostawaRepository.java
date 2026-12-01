package pl.hurtownia.dostawa;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Dostęp do dostaw w bazie danych.
 * @author Mitka7
 */
public interface DostawaRepository extends JpaRepository<Dostawa, Long> {
}
