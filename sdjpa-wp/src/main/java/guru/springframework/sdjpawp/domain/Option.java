package guru.springframework.sdjpawp.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "wp_options", indexes = {
	@Index(name = "option_name", columnList = "option_name")
})
public class Option {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "option_id")
	private Long id;
	@Column(name = "option_name", length = 191)
	@Size(max = 191)
	private String name;
	@Column(name = "option_value", columnDefinition = "longtext")
	@Lob
	private String value;
	@Column(name = "autoload", length = 20)
	@Size(max = 20)
	private String autoload;
}
