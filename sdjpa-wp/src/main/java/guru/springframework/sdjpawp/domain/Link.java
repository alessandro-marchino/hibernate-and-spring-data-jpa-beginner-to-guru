package guru.springframework.sdjpawp.domain;

import java.time.LocalDateTime;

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
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "wp_links", indexes = {
	@Index(name = "link_visible", columnList = "link_visible")
})
public class Link {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "link_id")
	private Long id;
	@Column(name = "link_url", length = 255)
	@URL
	@Size(max = 255)
	private String url;
	@Column(name = "link_name", length = 255)
	@Size(max = 255)
	private String name;
	@Column(name = "link_image", length = 255)
	@Size(max = 255)
	private String image;
	@Column(name = "link_target", length = 25)
	@Size(max = 25)
	private String target;
	@Column(name = "link_description", length = 255)
	@Size(max = 255)
	private String description;
	@Column(name = "link_visible", length = 20)
	@Size(max = 20)
	private String visible;
	@ManyToOne
	@JoinColumn(name = "link_owner")
	private User owner;
	@Column(name = "link_rating")
	private Integer rating;
	@Column(name = "link_updated")
	private LocalDateTime updated;
	@Column(name = "link_rel", length = 255)
	@Size(max = 255)
	private String rel;
	@Column(name = "link_notes", columnDefinition = "mediumtext")
	@Lob
	private String notes;
	@Column(name = "link_rss", length = 255)
	@Size(max = 255)
	private String rss;

}
