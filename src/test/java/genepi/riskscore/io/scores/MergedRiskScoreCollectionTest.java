package genepi.riskscore.io.scores;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import genepi.riskscore.model.ReferenceVariant;

public class MergedRiskScoreCollectionTest {

	/**
	 * The collection has two rows for the same variant, with swapped alleles:
	 *
	 * <pre>
	 * chr_position  effect_allele  other_allele  A    B
	 * 100           T              C             1.0
	 * 100           T              G                  5.0
	 * 100           C              T                  1.0
	 * </pre>
	 *
	 * In score B, each C adds 1.0. So each T has to count as -1.0.
	 */
	@Test
	public void testRowsWithSwappedAlleles() throws Exception {
		MergedRiskScoreCollection collection = new MergedRiskScoreCollection(
				"test-data/collection.swapped-alleles.txt.gz", null);
		collection.buildIndex("1", null, null, null);

		int scoreB = 1;
		ReferenceVariant variant = collection.getVariant(scoreB, 100, "T", "C");

		assertEquals("T", variant.getEffectAllele());
		assertEquals(-1.0, variant.getEffectWeight(), 0.0001);
	}

}
