package guru.springframework.sdjpawp.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "wp_termmeta", indexes = {
	@Index(name = "comment_post_ID", columnList = "comment_post_ID"),
	@Index(name = "comment_approved_date_gmt", columnList = "comment_approved, comment_date_gmt"),
	@Index(name = "comment_date_gmt", columnList = "comment_date_gmt"),
	@Index(name = "comment_parent", columnList = "comment_parent"),
	@Index(name = "comment_author_email", columnList = "comment_author_email")
})
public class TermMeta {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "meta_id")
	private Long id;
	@ManyToOne
	@JoinColumn(name = "term_id")
	private Term term;
	@Column(name = "meta_key", length = 255)
	@Size(max = 255)
	private String key;
	@Column(name = "meta_value", columnDefinition = "longtext")
	@Lob
	private String value;
}
