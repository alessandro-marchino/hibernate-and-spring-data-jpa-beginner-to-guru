package guru.springframework.sdjpamultidb.repositories.pan;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import guru.springframework.sdjpamultidb.domain.pan.CreditCardPAN;

public interface CreditCardPanRepository extends JpaRepository<CreditCardPAN, Long> {
	Optional<CreditCardPAN> findByCreditCardId(Long id);
}
