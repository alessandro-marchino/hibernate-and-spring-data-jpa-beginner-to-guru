package guru.springframework.orderservice.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public class CustomerTest {

	private Validator validator;

	@BeforeEach
	void setUp() {
		ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
		validator = factory.getValidator();
	}

	@Test
	void testCustomerInvalidCustomerName() {
		Customer customer = Customer.builder()
			.customerName("Name that exceeds the maximum tolerable size of 50!")
			.build();
		Set<ConstraintViolation<Customer>> violations = validator.validate(customer);
		assertThat(violations).hasSize(1);
		for(ConstraintViolation<Customer> violation : violations) {
			assertThat(violation.getPropertyPath().toString()).isEqualTo("customerName");
		}
	}

	@Test
	void testCustomerInvalidCustomerEmailSize() {
		Customer customer = Customer.builder()
			.email("veryverylong.emailaddress@thatmustexceedtheveryimprobablelengthof255.forthefieldtoactuallygiveanerrorbutshouldstillbeinthecorrect.rfcformforanemailaddresssinceweareonlycheckingthesize.oftheemailaddresandnottherfccompliance.ofthesyntaxthatshoulderroronlyforthesize.com")
			.build();
		Set<ConstraintViolation<Customer>> violations = validator.validate(customer);
		assertThat(violations).hasSize(1);
		for(ConstraintViolation<Customer> violation : violations) {
			assertThat(violation.getPropertyPath().toString()).isEqualTo("email");
			assertThat(violation.getConstraintDescriptor().getAnnotation().annotationType()).isEqualTo(Size.class);
		}
	}

	@Test
	void testCustomerInvalidCustomerEmailSyntax() {
		Customer customer = Customer.builder()
			.email("invalid email address")
			.build();
		Set<ConstraintViolation<Customer>> violations = validator.validate(customer);
		assertThat(violations).hasSize(1);
		for(ConstraintViolation<Customer> violation : violations) {
			assertThat(violation.getPropertyPath().toString()).isEqualTo("email");
			assertThat(violation.getConstraintDescriptor().getAnnotation().annotationType()).isEqualTo(Email.class);
		}
	}

	@Test
	void testCustomerInvalidCustomerPhone() {
		Customer customer = Customer.builder()
			.phone("01234567890123456789011")
			.build();
		Set<ConstraintViolation<Customer>> violations = validator.validate(customer);
		assertThat(violations).hasSize(1);
		for(ConstraintViolation<Customer> violation : violations) {
			assertThat(violation.getPropertyPath().toString()).isEqualTo("phone");
			assertThat(violation.getConstraintDescriptor().getAnnotation().annotationType()).isEqualTo(Size.class);
		}
	}

	@Test
	void testCustomerInvalidCustomerAddressAddress() {
		Customer customer = Customer.builder()
			.address(Address.builder()
				.address("My long address that should exceed 30 characters")
				.build())
			.build();
		Set<ConstraintViolation<Customer>> violations = validator.validate(customer);
		assertThat(violations).hasSize(1);
		for(ConstraintViolation<Customer> violation : violations) {
			assertThat(violation.getPropertyPath().toString()).isEqualTo("address.address");
			assertThat(violation.getConstraintDescriptor().getAnnotation().annotationType()).isEqualTo(Size.class);
		}
	}

	@Test
	void testCustomerInvalidCustomerAddressCity() {
		Customer customer = Customer.builder()
			.address(Address.builder()
				.city("My long city that should exceed 30 characters")
				.build())
			.build();
		Set<ConstraintViolation<Customer>> violations = validator.validate(customer);
		assertThat(violations).hasSize(1);
		for(ConstraintViolation<Customer> violation : violations) {
			assertThat(violation.getPropertyPath().toString()).isEqualTo("address.city");
			assertThat(violation.getConstraintDescriptor().getAnnotation().annotationType()).isEqualTo(Size.class);
		}
	}

	@Test
	void testCustomerInvalidCustomerAddressState() {
		Customer customer = Customer.builder()
			.address(Address.builder()
				.state("My long state that should exceed 30 characters")
				.build())
			.build();
		Set<ConstraintViolation<Customer>> violations = validator.validate(customer);
		assertThat(violations).hasSize(1);
		for(ConstraintViolation<Customer> violation : violations) {
			assertThat(violation.getPropertyPath().toString()).isEqualTo("address.state");
			assertThat(violation.getConstraintDescriptor().getAnnotation().annotationType()).isEqualTo(Size.class);
		}
	}

	@Test
	void testCustomerInvalidCustomerAddressZipCode() {
		Customer customer = Customer.builder()
			.address(Address.builder()
				.zipCode("My long zipCode that should exceed 30 characters")
				.build())
			.build();
		Set<ConstraintViolation<Customer>> violations = validator.validate(customer);
		assertThat(violations).hasSize(1);
		for(ConstraintViolation<Customer> violation : violations) {
			assertThat(violation.getPropertyPath().toString()).isEqualTo("address.zipCode");
			assertThat(violation.getConstraintDescriptor().getAnnotation().annotationType()).isEqualTo(Size.class);
		}
	}

	@Test
	void testCustomerValid() {
		Customer customer = Customer.builder()
			.customerName("A normal customer name")
			.phone("0123456789")
			.email("just.anormal.email.address@correctlyset.com")
			.address(Address.builder()
				.city("A city")
				.state("A state")
				.address("An address")
				.zipCode("01234")
				.build())
			.build();
		Set<ConstraintViolation<Customer>> violations = validator.validate(customer);
		assertThat(violations).isEmpty();
	}
}
