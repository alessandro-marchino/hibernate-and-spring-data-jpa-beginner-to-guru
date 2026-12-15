package guru.springframework.sdjpacreditcard.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.context.SpringBootTest;

import guru.springframework.sdjpacreditcard.domain.CreditCard;
import guru.springframework.sdjpacreditcard.services.EncryptionService;
import lombok.extern.slf4j.Slf4j;

@SpringBootTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
@Slf4j
public class CreditCardRepositoryTest {
	private final String CREDIT_CARD = "123456789000000";
	@Autowired CreditCardRepository repository;
	@Autowired EncryptionService encryptionService;

	@Test
	void testSaveAndStoreCreditCard() {
		CreditCard creditCard = CreditCard.builder()
			.creditCardNumber(CREDIT_CARD)
			.cvv("123")
			.expirationDate("12/2028")
			.build();
		CreditCard savedCC = repository.saveAndFlush(creditCard);

		log.info("Getting CC from database: {}", savedCC.getCreditCardNumber());
		log.info("CC at rest: {}", encryptionService.encrypt(CREDIT_CARD));
		CreditCard fetchedCC = repository.findById(savedCC.getId()).get();
		assertThat(savedCC.getCreditCardNumber()).isEqualTo(fetchedCC.getCreditCardNumber());
	}
}
