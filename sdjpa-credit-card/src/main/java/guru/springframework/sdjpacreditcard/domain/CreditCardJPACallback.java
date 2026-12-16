package guru.springframework.sdjpacreditcard.domain;

import guru.springframework.sdjpacreditcard.config.SpringContextHelper;
import guru.springframework.sdjpacreditcard.services.EncryptionService;
import jakarta.persistence.PostLoad;
import jakarta.persistence.PostPersist;
import jakarta.persistence.PostUpdate;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class CreditCardJPACallback {

	@PrePersist
	@PreUpdate
	public void beforeInsertOrUpdate(CreditCard creditCard) {
		log.info("Before insert/update was called");
		creditCard.setCreditCardNumber(getEncryptionService().encrypt(creditCard.getCreditCardNumber()));
	}

	@PostPersist
	@PostLoad
	@PostUpdate
	public void postLoad(CreditCard creditCard) {
		log.info("PostLoad was called");
		creditCard.setCreditCardNumber(getEncryptionService().decrypt(creditCard.getCreditCardNumber()));
	}

	private EncryptionService getEncryptionService() {
		return SpringContextHelper.getApplicationContext().getBean(EncryptionService.class);
	}
}
