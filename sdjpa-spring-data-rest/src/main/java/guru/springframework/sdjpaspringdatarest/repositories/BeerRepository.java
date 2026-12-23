package guru.springframework.sdjpaspringdatarest.repositories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import guru.springframework.sdjpaspringdatarest.domain.Beer;
import guru.springframework.sdjpaspringdatarest.domain.BeerStyle;

@RepositoryRestResource(path = "beer")
public interface BeerRepository extends JpaRepository<Beer, UUID> {

	Page<Beer> findAllByBeerName(String beerName, Pageable pageable);
	Page<Beer> findAllByBeerStyle(BeerStyle beerStyle, Pageable pageable);
	Page<Beer> findAllByBeerNameAndBeerStyle(String beerName, BeerStyle beerStyle, Pageable pageable);
	Optional<Beer> findByUpc(String upc);
}
