package guru.springframework.sdjpamultidb.repositories.creditcard;

import org.springframework.data.jpa.repository.JpaRepository;

import guru.springframework.sdjpamultidb.domain.creditcard.CreditCard;

public interface CreditCardRepository extends JpaRepository<CreditCard, Long> {
	// Empty
}
