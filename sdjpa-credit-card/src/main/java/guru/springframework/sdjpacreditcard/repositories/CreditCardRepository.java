package guru.springframework.sdjpacreditcard.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import guru.springframework.sdjpacreditcard.domain.CreditCard;

public interface CreditCardRepository extends JpaRepository<CreditCard, Long> {

}
