package guru.springframework.sdjpawp.domain;

import java.time.LocalDateTime;
import java.util.Set;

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
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "wp_posts", indexes = {
	@Index(name = "post_name", columnList = "post_name"),
	@Index(name = "type_status_date", columnList = "post_type, post_status, post_date, ID"),
	@Index(name = "post_parent", columnList = "post_parent"),
	@Index(name = "post_author", columnList = "post_author")
})
public class Post {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID")
	private Long id;

	@ManyToOne
	@JoinColumn(name = "post_author")
	private User author;
	@Column(name = "post_date")
	private LocalDateTime date;
	@Column(name = "post_date_gmt")
	private LocalDateTime dateGmt;
	@Column(name = "post_content", columnDefinition = "longtext")
	@Lob
	private String content;
	@Column(name = "post_title", columnDefinition = "text")
	@Lob
	private String title;
	@Column(name = "post_excerpt", columnDefinition = "text")
	@Lob
	private String excerpt;
	@Column(name = "post_status", length = 20)
	@Size(max = 20)
	private String status;
	@Column(name = "comment_status", length = 20)
	@Size(max = 20)
	private String commentStatus;
	@Column(name = "ping_status", length = 20)
	@Size(max = 20)
	private String pingStatus;
	@Column(name = "post_password", length = 255)
	@Size(max = 255)
	private String password;
	@Column(name = "post_name", length = 200)
	@Size(max = 200)
	private String name;
	@Column(name = "to_ping", columnDefinition = "text")
	@Lob
	private String toPing;
	@Column(name = "pinged", columnDefinition = "text")
	@Lob
	private String pinged;
	@Column(name = "post_modified")
	private LocalDateTime modified;
	@Column(name = "post_modified_gmt")
	private LocalDateTime modified_gmt;
	@Column(name = "post_content_filtered", columnDefinition = "longtext")
	@Lob
	private String content_filtered;

	@ManyToOne
	@JoinColumn(name = "post_parent")
	private Post parent;
	@OneToMany(mappedBy = "parent")
	private Set<Post> children;

	@Column(name = "guid", length = 255)
	@Size(max = 255)
	private String guid;
	@Column(name = "menu_order")
	private Integer menuOrder;
	@Column(name = "post_type", length = 20)
	@Size(max = 20)
	private String type;
	@Column(name = "post_mime_type", length = 100)
	@Size(max = 100)
	private String mimeType;
	@Column(name = "comment_count")
	private Long commentCount;

	@OneToMany(mappedBy = "post")
	private Set<PostMeta> postMetas;
	@OneToMany(mappedBy = "post")
	private Set<Comment> comments;
}
