package guru.springframework.sdjpaspringdatarest.repositories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import guru.springframework.sdjpaspringdatarest.domain.Beer;
import guru.springframework.sdjpaspringdatarest.domain.BeerStyle;

public interface BeerRepository extends JpaRepository<Beer, UUID> {

	Page<Beer> findAllByBeerName(String beerName, Pageable pageable);
	Page<Beer> findAllByBeerStyle(BeerStyle beerStyle, Pageable pageable);
	Page<Beer> findAllByBeerNameAndBeerStyle(String beerName, BeerStyle beerStyle, Pageable pageable);
	Optional<Beer> findByUpc(String upc);
}
