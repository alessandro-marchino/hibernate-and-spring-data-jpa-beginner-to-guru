package guru.springframework.sdjpainheritance.domain.singletable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@DiscriminatorValue("truck")
@Getter
@Setter
public class Truck extends Vehicle {
	private Integer payload;
}
