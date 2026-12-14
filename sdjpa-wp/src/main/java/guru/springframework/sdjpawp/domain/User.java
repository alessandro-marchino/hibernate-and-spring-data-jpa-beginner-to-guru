package guru.springframework.sdjpawp.domain;

import java.time.LocalDateTime;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "wp_users")
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID")
	private Long id;
	@Column(name = "user_login")
	private String login;
	@Column(name = "user_pass")
	private String password;
	@Column(name = "user_nicename")
	private String nicename;
	@Column(name = "user_email")
	private String email;
	@Column(name = "user_url")
	private String url;
	@Column(name = "user_registered")
	private LocalDateTime registered;
	@Column(name = "user_activation_key")
	private String activationKey;
	@Column(name = "user_status")
	private Integer status;
	@Basic(optional = false)
	private String displayName;
}
