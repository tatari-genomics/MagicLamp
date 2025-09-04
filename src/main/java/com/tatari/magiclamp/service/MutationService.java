package com.tatari.magiclamp.service;

import java.util.List;

import com.tatari.magiclamp.domain.Mutation;

public interface MutationService {

	/**
	 * Used to find frameshift and nonsense mutations
	 * @param consequences
	 * @param gene
	 * @param protpos
	 * @return
	 */
	List<Mutation> findFrameshiftAndNonsenseMutationsInGene(List<String> consequences, String gene, Integer protpos);

	/** 
	 * Used to find inframe deletions and contains logic to count nested smaller inframe deletions.
	 * @param consequences
	 * @param gene
	 * @param hgvsc
	 * @return
	 */
	List<Mutation> findMatchingInframeDeletionsInGene(List<String> consequences, String gene, String hgvsc);

	/**
	 * Used to find missense, delins, inframe insertions and splice and translation start site mutations
	 * @param variantClassifications
	 * @param gene
	 * @param hgvsc
	 * @return
	 */
	List<Mutation> findMatchingMutationsInGeneByHgvs(List<String> variantClassifications, String gene,String hgvsc);

	/**
	 * Finds the number of unique patient ids.
	 * This could be used to assess for those variants that are close to threshold if there is a risk that multiple variants may have been counted in error.
	 * @param mutations
	 * @return
	 */
	Integer getUniquePatientCount(List<Mutation> mutations);

}
