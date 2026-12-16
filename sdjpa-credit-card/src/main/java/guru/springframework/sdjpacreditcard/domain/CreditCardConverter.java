package guru.springframework.sdjpacreditcard.domain;

import guru.springframework.sdjpacreditcard.config.SpringContextHelper;
import guru.springframework.sdjpacreditcard.services.EncryptionService;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import lombok.extern.slf4j.Slf4j;

@Converter
@Slf4j
public class CreditCardConverter implements AttributeConverter<String, String> {

	@Override
	public String convertToDatabaseColumn(String attribute) {
		log.info("Inside convertToDatabaseColumn");
		return getEncryptionService().encrypt(attribute);
	}

	@Override
	public String convertToEntityAttribute(String dbData) {
		log.info("Inside convertToEntityAttribute");
		return getEncryptionService().decrypt(dbData);
	}

	private EncryptionService getEncryptionService() {
		return SpringContextHelper.getApplicationContext().getBean(EncryptionService.class);
	}
}
