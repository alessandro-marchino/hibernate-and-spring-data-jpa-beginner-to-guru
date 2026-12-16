package guru.springframework.sdjpacreditcard.domain;

import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Slf4j
// @EntityListeners(CreditCardJPACallback.class)
public class CreditCard {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	// @EncryptedString
	@Convert(converter = CreditCardConverter.class)
	private String creditCardNumber;
	private String cvv;
	private String expirationDate;

	// @PrePersist
	// public void prePersistCallback() {
	// 	log.info("JPA PrePersist callback was called");
	// }
}
