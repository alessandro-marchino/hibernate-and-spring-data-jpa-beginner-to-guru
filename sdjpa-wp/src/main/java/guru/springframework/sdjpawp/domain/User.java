package guru.springframework.sdjpawp.domain;

import java.time.LocalDateTime;
import java.util.Set;

import org.hibernate.validator.constraints.URL;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "wp_users", indexes = {
	@Index(columnList = "user_login", name = "user_login_key"),
	@Index(columnList = "user_nicename", name = "user_nicename"),
	@Index(columnList = "user_email", name = "user_email"),
})
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID")
	private Long id;
	@Column(name = "user_login", length = 60)
	@Size(max = 60)
	private String login;
	@Column(name = "user_pass", length = 255)
	@Size(max = 255)
	private String password;
	@Column(name = "user_nicename", length = 50)
	@Size(max = 50)
	private String nicename;
	@Column(name = "user_email", length = 100)
	@Size(max = 100)
	@Email
	private String email;
	@Column(name = "user_url", length = 100)
	@Size(max = 100)
	@URL
	private String url;
	@Column(name = "user_registered")
	private LocalDateTime registered;
	@Column(name = "user_activation_key", length = 255)
	@Size(max = 255)
	private String activationKey;
	@Column(name = "user_status")
	private Integer status;
	@Basic(optional = false)
	@Size(max = 250)
	private String displayName;

	@OneToMany
	@JoinColumn(name = "user_id")
	private Set<UserMeta> userMetas;

	@OneToMany
	@JoinColumn(name = "user_id")
	private Set<Comment> comments;

	@OneToMany(mappedBy = "owner")
	private Set<Link> links;

	@OneToMany(mappedBy = "author")
	private Set<Post> posts;
}
