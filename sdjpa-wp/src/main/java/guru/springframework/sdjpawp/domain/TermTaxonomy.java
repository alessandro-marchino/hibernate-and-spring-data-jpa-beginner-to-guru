package guru.springframework.sdjpawp.domain;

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
@Table(name = "wp_term_taxonomy", indexes = {
	@Index(name = "taxonomy", columnList = "taxonomy"),
	@Index(name = "term_id_taxonomy", columnList = "term_id, taxonomy", unique = true)
})
public class TermTaxonomy {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "term_taxonomy_id")
	private Long id;
	@ManyToOne
	@JoinColumn(name = "term_id")
	private Term term;
	@Column(name = "taxonomy", length = 32)
	@Size(max = 32)
	private String taxonomy;
	@Column(name = "description", columnDefinition = "longtext")
	@Lob
	private String description;

	@ManyToOne
	@JoinColumn(name = "parent")
	private TermTaxonomy parent;
	@OneToMany(mappedBy = "parent")
	private Set<TermTaxonomy> children;

	@Column(name = "count")
	private Long count;

	@OneToMany(mappedBy = "termTaxonomy")
	private Set<TermRelationship> termRelationships;
}
