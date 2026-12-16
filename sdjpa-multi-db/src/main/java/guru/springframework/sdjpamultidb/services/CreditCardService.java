package guru.springframework.sdjpamultidb.services;

import guru.springframework.sdjpamultidb.domain.creditcard.CreditCard;

public interface CreditCardService {
	CreditCard getCreditCardById(Long id);
}
