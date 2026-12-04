package guru.springframework.orderservice.domain;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@Embeddable
public class Address {
	@Size(max = 30)
	private String address;
	@Size(max = 30)
	private String city;
	@Size(max = 30)
	private String state;
	@Size(max = 30)
	private String zipCode;

}
