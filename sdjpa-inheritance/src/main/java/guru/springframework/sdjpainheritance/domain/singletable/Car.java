package guru.springframework.sdjpainheritance.domain.singletable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@DiscriminatorValue("car")
@Getter
@Setter
public class Car extends Vehicle {
	private String trimLevel;
}
