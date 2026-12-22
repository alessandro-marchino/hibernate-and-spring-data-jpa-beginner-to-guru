package guru.springframework.sdjpamultidb.domain.creditcard;

import guru.springframework.sdjpamultidb.domain.CreditCardConverter;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class CreditCard {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Convert(converter = CreditCardConverter.class)
	private String cvv;

	@Convert(converter = CreditCardConverter.class)
	private String expirationDate;

	@Transient
	private String creditCardNumber;
	@Transient
	private String firstName;
	@Transient
	private String lastName;
	@Transient
	private String zipCode;
}
