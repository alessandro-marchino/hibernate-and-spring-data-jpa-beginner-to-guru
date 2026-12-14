package guru.springframework.sdjpawp.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "wp_usermeta", indexes = {
	@Index(columnList = "user_id", name = "user_id"),
	@Index(columnList = "meta_key", name = "meta_key")
})
public class UserMeta {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "umeta_id")
	private Long id;
	@ManyToOne
	private User user;
	// private Long userId;
	@Size(max = 255)
	@Column(length = 255)
	private String metaKey;
	@Lob
	@Column(columnDefinition = "longtext")
	private String metaValue;
}
