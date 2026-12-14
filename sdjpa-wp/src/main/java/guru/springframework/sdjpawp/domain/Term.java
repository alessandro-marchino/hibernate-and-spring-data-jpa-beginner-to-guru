package guru.springframework.sdjpawp.domain;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "wp_terms", indexes = {
	@Index(name = "slug", columnList = "slug"),
	@Index(name = "name", columnList = "name")
})
public class Term {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "term_id")
	private Long id;
	@Column(name = "name", length = 200)
	@Size(max = 200)
	private String name;
	@Column(name = "slug", length = 200)
	@Size(max = 200)
	private String slug;
	@Column(name = "term_group")
	private Long group;

	@OneToMany(mappedBy = "term")
	private Set<TermMeta> termMetas;
	@OneToMany(mappedBy = "term")
	private Set<TermTaxonomy> termTaxonomies;
}
