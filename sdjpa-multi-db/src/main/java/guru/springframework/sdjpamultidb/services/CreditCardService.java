package guru.springframework.sdjpamultidb.services;

import guru.springframework.sdjpamultidb.domain.creditcard.CreditCard;

public interface CreditCardService {
	CreditCard saveCreditCard(CreditCard cc);
	CreditCard getCreditCardById(Long id);
}
