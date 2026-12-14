package guru.springframework.sdjpawp.domain;

import java.time.LocalDateTime;
import java.util.Set;

import org.hibernate.validator.constraints.IpAddress;
import org.hibernate.validator.constraints.URL;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "wp_comments", indexes = {
	@Index(name = "comment_post_ID", columnList = "comment_post_ID"),
	@Index(name = "comment_approved_date_gmt", columnList = "comment_approved, comment_date_gmt"),
	@Index(name = "comment_date_gmt", columnList = "comment_date_gmt"),
	@Index(name = "comment_parent", columnList = "comment_parent"),
	@Index(name = "comment_author_email", columnList = "comment_author_email")
})
public class Comment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "comment_ID")
	private Long id;
	@ManyToOne
	@JoinColumn(name = "comment_post_ID")
	private Post post;
	@Column(name = "comment_author", columnDefinition = "tinytext")
	private String author;
	@Column(name = "comment_author_email", length = 100)
	@Size(max = 100)
	@Email
	private String email;
	@Column(name = "comment_author_url", length = 200)
	@Size(max = 200)
	@URL
	private String url;
	@Column(name = "comment_author_IP", length = 100)
	@Size(max = 100)
	@IpAddress
	private String ip;
	@Column(name = "comment_date")
	private LocalDateTime date;
	@Column(name = "comment_date_gmt")
	private LocalDateTime dateGmt;
	@Column(name = "comment_content", columnDefinition = "text")
	@Lob
	private String content;
	@Column(name = "comment_karma")
	private Integer karma;
	@Column(name = "comment_approved", length = 20)
	@Size(max = 20)
	private String approved;
	@Column(name = "comment_agent", length = 255)
	@Size(max = 255)
	private String agent;
	@Column(name = "comment_type", length = 20)
	@Size(max = 20)
	private String type;

	@ManyToOne
	@JoinColumn(name = "comment_parent")
	private Comment parent;
	@OneToMany(mappedBy = "parent")
	private Set<Comment> children;

	@ManyToOne
	private User user;

	@OneToMany(mappedBy = "comment")
	private Set<CommentMeta> commentMetas;
}
