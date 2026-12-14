package guru.springframework.sdjpawp.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "wp_term_relationships", indexes = {
	@Index(name = "term_taxonomy_id", columnList = "term_taxonomy_id")
})
public class TermRelationship {
	@EmbeddedId
	private TermRelationshipId id;
	@Column(name = "term_order")
	private Integer order;

	@MapsId("termTaxonomyId")
	@JoinColumn(name="term_taxonomy_id", referencedColumnName="term_taxonomy_id")
	@OneToOne TermTaxonomy termTaxonomy;

	@Embeddable
	@Getter
	@Setter
	@EqualsAndHashCode
	public static class TermRelationshipId {
		@Column(name = "object_id")
		private Long objectId;
		@Column(name = "term_taxonomy_id")
		private Long termTaxonomyId;
	}
}
