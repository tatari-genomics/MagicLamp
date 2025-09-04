package com.tatari.magiclamp.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tatari.magiclamp.domain.Mutation;

import com.tatari.magiclamp.repository.MutationRepository;

@Service
public class MutationServiceImpl implements MutationService {
	
	private MutationRepository mutationRepository;
	
	@Autowired
	public MutationServiceImpl(MutationRepository mutationRepository) {

		this.mutationRepository = mutationRepository;

	}


	@Override
	public List<Mutation> findMatchingInframeDeletionsInGene(List<String> variantClassifications, String gene, String hgvs) {
		
		System.out.println("In findMatchingInframeDeletionsInGene with hgvs " + hgvs + " and gene " + gene + " and variant classification/s " + variantClassifications);
		int exactMatches = 0;
		int partialMatches = 0;
		List<Mutation> overlappingInframeDeletions = new ArrayList<Mutation>();
		List<Mutation> inframeDeletionsInGene = mutationRepository.findByVariantClassificationInAndGeneOrderByProtposAscPatientAsc(variantClassifications, gene);
		for(Mutation inframeDeletion: inframeDeletionsInGene) {
			
			if(inframeDeletion.inframeDeletionMatchesOrIsSmaller(hgvs)) {

				overlappingInframeDeletions.add(inframeDeletion);
				//following conditional blocks are really just for testing.
				if(hgvs.startsWith("p.")) {
					
					if(inframeDeletion.getHgvsp().equals(hgvs)) {
						exactMatches++;
					} else {
						System.out.println("Found partial match: " + inframeDeletion.getHgvsp());
						partialMatches++;
					}
				} else if (hgvs.startsWith("c.")) {
					if(inframeDeletion.getHgvsc().equals(hgvs)) {
						exactMatches++;
					} else {
						System.out.println("Found partial match: " + inframeDeletion.getHgvsc());
						partialMatches++;
					}
				} 
			}
		}
		System.out.println("Found " + exactMatches + " exact matches and " + partialMatches + " partial matches.");
		return overlappingInframeDeletions;
	}

	@Override
	public List<Mutation> findFrameshiftAndNonsenseMutationsInGene(List<String> variantClassifications, String gene, Integer firstProteinChanged) {
		
		System.out.println("In findFrameshiftAndNonsenseMutationsInGene with codon " + firstProteinChanged + " and gene " + gene + " and variant classification/s " + variantClassifications);
		return mutationRepository.findByVariantClassificationInAndGeneAndHgvspCodonGreaterThanEqualOrderByProtposAscPatientAsc(variantClassifications, gene, firstProteinChanged);
	}
	
	/**
	 * Find mutations of the specified variant classification/s in the specified gene that match a p. or c. hgvs value.
	 * If hgvs is not provided return all mutations of the specified variant classification/s in the specified gene.
	 * If hgvs is specified but does not start with c. or p. return an empty list.
	 * If variant classification is not specified then as above but without searching by variant classification
	 */
	@Override
	public List<Mutation> findMatchingMutationsInGeneByHgvs(List<String> variantClassifications, String gene, String hgvs) {
		
		System.out.println("In findMatchingMutationsInGeneByHgvs with hgvs " + hgvs + " and gene " + gene + " and variant classification/s " + variantClassifications);

		if(variantClassifications.contains("Not_Specified")) {
			if(hgvs == null || hgvs.isEmpty()) {
				return mutationRepository.findByGeneOrderByProtposAscPatientAsc(gene);
			} else if (hgvs.startsWith("c.")) {
				return mutationRepository.findByGeneAndHgvscOrderByPatient(gene,  hgvs);
			} else if (hgvs.startsWith("p.")) {
				return mutationRepository.findByGeneAndHgvspOrderByPatient(gene,  hgvs);
			} else {
				return new ArrayList<Mutation>();
			}
		} else {
			if(hgvs == null || hgvs.isEmpty()) {
				return mutationRepository.findByVariantClassificationInAndGeneOrderByProtposAscPatientAsc(variantClassifications, gene);
			} else if (hgvs.startsWith("c.")) {
				return mutationRepository.findByVariantClassificationInAndGeneAndHgvscOrderByPatient(variantClassifications, gene,  hgvs);
			} else if (hgvs.startsWith("p.")) {
				return mutationRepository.findByVariantClassificationInAndGeneAndHgvspOrderByPatient(variantClassifications, gene,  hgvs);
			} else {
				return new ArrayList<Mutation>();
			}
		}	
	}

	@Override
	public Integer getUniquePatientCount(List<Mutation> mutations) {
		Set<String> uniquePatientIdentifiers = new HashSet<String>();
		for(Mutation mutation: mutations) {
			
			uniquePatientIdentifiers.add(mutation.getPatient());
		}
		return uniquePatientIdentifiers.size();
	}
}
