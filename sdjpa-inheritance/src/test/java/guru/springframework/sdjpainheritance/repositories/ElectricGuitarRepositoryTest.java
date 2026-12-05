package guru.springframework.sdjpainheritance.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import guru.springframework.sdjpainheritance.domain.joined.ElectricGuitar;

@DataJpaTest
public class ElectricGuitarRepositoryTest {
	@Autowired ElectricGuitarRepository repository;

	@Test
	void testInsert() {
		ElectricGuitar eg = new ElectricGuitar();
		eg.setNumberOfStrings(12);
		eg.setNumberOfPickups(50);
		ElectricGuitar saved = repository.save(eg);

		assertThat(saved.getId()).isNotNull();
	}
}
