package guru.springframework.sdjpamultidb.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import guru.springframework.sdjpamultidb.domain.cardholder.CreditCardHolder;
import guru.springframework.sdjpamultidb.domain.creditcard.CreditCard;
import guru.springframework.sdjpamultidb.domain.pan.CreditCardPAN;
import guru.springframework.sdjpamultidb.repositories.cardholder.CreditCardHolderRepository;
import guru.springframework.sdjpamultidb.repositories.creditcard.CreditCardRepository;
import guru.springframework.sdjpamultidb.repositories.pan.CreditCardPanRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CreditCardServiceImpl implements CreditCardService {
	private final CreditCardHolderRepository creditCardHolderRepository;
	private final CreditCardPanRepository creditCardPanRepository;
	private final CreditCardRepository creditCardRepository;

	@Override
	@Transactional
	public CreditCard getCreditCardById(Long id) {
		CreditCard cc = creditCardRepository.findById(id).orElseThrow();
		CreditCardHolder cch = creditCardHolderRepository.findByCreditCardId(id).orElseThrow();
		CreditCardPAN ccp = creditCardPanRepository.findByCreditCardId(id).orElseThrow();

		cc.setCreditCardNumber(ccp.getCreditCardNumber());
		cc.setFirstName(cch.getFirstName());
		cc.setLastName(cch.getLastName());
		cc.setZipCode(cch.getZipCode());

		return cc;
	}

	@Override
	@Transactional
	public CreditCard saveCreditCard(CreditCard cc) {
		CreditCard savedCC = creditCardRepository.save(cc);

		savedCC.setFirstName(cc.getFirstName());
		savedCC.setLastName(cc.getLastName());
		savedCC.setZipCode(cc.getZipCode());
		savedCC.setCreditCardNumber(cc.getCreditCardNumber());

		creditCardHolderRepository.save(CreditCardHolder.builder()
			.creditCardId(savedCC.getId())
			.firstName(savedCC.getFirstName())
			.lastName(savedCC.getLastName())
			.zipCode(savedCC.getZipCode())
			.build());

		creditCardPanRepository.save(CreditCardPAN.builder()
			.creditCardNumber(savedCC.getCreditCardNumber())
			.creditCardId(savedCC.getId())
			.build());
		return savedCC;
	}
}
