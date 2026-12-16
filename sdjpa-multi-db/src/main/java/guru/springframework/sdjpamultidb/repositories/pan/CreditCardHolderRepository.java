package guru.springframework.sdjpamultidb.repositories.pan;

import org.springframework.data.jpa.repository.JpaRepository;

import guru.springframework.sdjpamultidb.domain.pan.CreditCardPAN;

public interface CreditCardHolderRepository extends JpaRepository<CreditCardPAN, Long> {
	// Empty
}
