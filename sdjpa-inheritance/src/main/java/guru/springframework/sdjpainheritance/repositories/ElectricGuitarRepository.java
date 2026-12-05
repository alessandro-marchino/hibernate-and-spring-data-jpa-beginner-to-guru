package guru.springframework.sdjpainheritance.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import guru.springframework.sdjpainheritance.domain.joined.ElectricGuitar;

public interface ElectricGuitarRepository extends JpaRepository<ElectricGuitar, Long> {
	// Empty
}
