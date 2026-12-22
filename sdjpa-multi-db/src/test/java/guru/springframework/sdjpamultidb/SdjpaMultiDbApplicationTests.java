package guru.springframework.sdjpamultidb;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import guru.springframework.sdjpamultidb.domain.creditcard.CreditCard;
import guru.springframework.sdjpamultidb.services.CreditCardService;

@SpringBootTest
class SdjpaMultiDbApplicationTests {

	@Autowired CreditCardService creditCardService;

	@Test
	void contextLoads() {
	}

	@Test
	void testSaveAndGetCreditCard() {
		CreditCard cc = CreditCard.builder()
			.firstName("Josh")
			.lastName("Thompson")
			.zipCode("12345")
			.creditCardNumber("123456")
			.cvv("123")
			.expirationDate("12/28")
			.build();

		CreditCard savedCC = creditCardService.saveCreditCard(cc);

		assertThat(savedCC).isNotNull();
		assertThat(savedCC.getId()).isNotNull();
		assertThat(savedCC.getCreditCardNumber()).isEqualTo("123456");

		CreditCard fetchedCreditCard = creditCardService.getCreditCardById(savedCC.getId());

		assertThat(fetchedCreditCard).isNotNull();
		assertThat(fetchedCreditCard.getId()).isEqualTo(savedCC.getId());
		assertThat(fetchedCreditCard.getCreditCardNumber()).isEqualTo("123456");
		assertThat(fetchedCreditCard.getFirstName()).isEqualTo("Josh");
		assertThat(fetchedCreditCard.getLastName()).isEqualTo("Thompson");
	}

}
