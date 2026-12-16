package guru.springframework.sdjpamultidb.repositories.cardholder;

import org.springframework.data.jpa.repository.JpaRepository;

import guru.springframework.sdjpamultidb.domain.cardholder.CreditCardHolder;

public interface CreditCardHolderRepository extends JpaRepository<CreditCardHolder, Long> {
	// Empty
}
