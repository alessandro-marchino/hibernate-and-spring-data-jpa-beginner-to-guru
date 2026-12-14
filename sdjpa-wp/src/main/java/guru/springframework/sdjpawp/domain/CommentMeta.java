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
@Table(name = "wp_commentmeta", indexes = {
	@Index(name = "comment_id", columnList = "comment_id"),
	@Index(name = "meta_key", columnList = "meta_key")
})
public class CommentMeta {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "meta_id")
	private Long id;

	@ManyToOne
	@JoinColumn(name = "comment_id")
	private Comment comment;

	@Column(name = "meta_key", length = 255)
	@Size(max = 255)
	private String key;
	@Column(name = "meta_value", columnDefinition = "longtext")
	@Lob
	private String value;
}
