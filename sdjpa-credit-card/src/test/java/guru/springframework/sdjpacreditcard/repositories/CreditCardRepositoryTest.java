package guru.springframework.sdjpacreditcard.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;

import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcOperations;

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
	@Autowired NamedParameterJdbcOperations jdbcTemplate;

	@Test
	void testSaveAndStoreCreditCard() {
		CreditCard creditCard = CreditCard.builder()
			.creditCardNumber(CREDIT_CARD)
			.cvv("123")
			.expirationDate("12/2028")
			.build();
		CreditCard savedCC = repository.saveAndFlush(creditCard);

		log.info("Getting CC from database: {}", savedCC.getCreditCardNumber());
		String encrypted = encryptionService.encrypt(CREDIT_CARD);
		log.info("CC at rest: {}", encrypted);

		Map<String, Object> dbRow = jdbcTemplate.queryForMap("SELECT * FROM credit_card WHERE id = :id", new MapSqlParameterSource("id", savedCC.getId()));
		String dbCardValue = (String) dbRow.get("credit_card_number");
		assertThat(dbCardValue).isEqualTo(encrypted);

		CreditCard fetchedCC = repository.findById(savedCC.getId()).get();
		assertThat(savedCC.getCreditCardNumber()).isEqualTo(fetchedCC.getCreditCardNumber());
	}
}
