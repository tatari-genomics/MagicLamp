package com.tatari.magiclamp.service;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.tatari.magiclamp.domain.Mutation;



@SpringBootTest
@RunWith(SpringRunner.class)
public class MutationServiceTests {

	@Autowired protected MutationService mutationService;
	

	
	@Test
	public void testFindMatchingMutationsInGeneByHgvs() {

		ArrayList<String> variantClassifications = new ArrayList<String>(Arrays.asList("Splice_Region","Splice_Site"));
		List<Mutation> mutations = mutationService.findMatchingMutationsInGeneByHgvs(variantClassifications, "DNMT3A", "c.1555-2A>G");
		assertEquals(7, mutations.size());
	
		variantClassifications = new ArrayList<String>(Arrays.asList("Translation_Start_Site"));
		mutations = mutationService.findMatchingMutationsInGeneByHgvs(variantClassifications, "EZH2", "c.1A>G");
		assertEquals(2, mutations.size());

		mutations = mutationService.findMatchingMutationsInGeneByHgvs(variantClassifications, "EZH2", null);
		assertEquals(3, mutations.size());
		
		mutations = mutationService.findMatchingMutationsInGeneByHgvs(variantClassifications, "EZH2", "");
		assertEquals(3, mutations.size());
		
		mutations = mutationService.findMatchingMutationsInGeneByHgvs(variantClassifications, "EZH2", "g.BLAH");
		assertEquals(0, mutations.size());
		
		variantClassifications = new ArrayList<String>(Arrays.asList("Missense_Mutation"));
		mutations = mutationService.findMatchingMutationsInGeneByHgvs(variantClassifications, "BRAF", "p.D594N");
		assertEquals(260, mutations.size());

		mutations = mutationService.findMatchingMutationsInGeneByHgvs(variantClassifications, "BRAF", "c.1780G>A");
		assertEquals(258, mutations.size());
		
		mutations = mutationService.findMatchingMutationsInGeneByHgvs(variantClassifications, "SOCS1", "p.A3T");
		assertEquals(13, mutations.size());
		
		variantClassifications = new ArrayList<String>(Arrays.asList("Not_Specified"));
		mutations = mutationService.findMatchingMutationsInGeneByHgvs(variantClassifications, "BRAF", "c.1405_1407delinsAGC");
		assertEquals(3, mutations.size());
		
		mutations = mutationService.findMatchingMutationsInGeneByHgvs(variantClassifications, "BRAF", "c.1798_1799delinsAG");
		assertEquals(54, mutations.size());
		
		mutations = mutationService.findMatchingMutationsInGeneByHgvs(variantClassifications, "BRAF", "p.G469S");
		assertEquals(24, mutations.size());
			
		mutations = mutationService.findMatchingMutationsInGeneByHgvs(variantClassifications, "BRAF", "g.BLAH");
		assertEquals(0, mutations.size());
		
		mutations = mutationService.findMatchingMutationsInGeneByHgvs(variantClassifications, "EZH2", null);
		assertEquals(4735, mutations.size());
		
		mutations = mutationService.findMatchingMutationsInGeneByHgvs(variantClassifications, "EZH2", "");
		assertEquals(4735, mutations.size());
		
		variantClassifications = new ArrayList<String>(Arrays.asList("In_Frame_Ins"));
		mutations = mutationService.findMatchingMutationsInGeneByHgvs(variantClassifications, "ERBB2", "p.Y772_A775dup");
		assertEquals(386, mutations.size());
	}
	
	@Test
	public void testFindMatchingInframeDeletionsInGene() {

		ArrayList<String> variantClassifications = new ArrayList<String>(Arrays.asList("In_Frame_Del"));
		List<Mutation> mutations = mutationService.findMatchingInframeDeletionsInGene(variantClassifications, "CREBBP", "p.S1680del");
		assertEquals(147, mutations.size());
	
		mutations = mutationService.findMatchingInframeDeletionsInGene(variantClassifications, "EGFR", "p.E746_A750del");
		assertEquals(2324, mutations.size());
	}
	
	@Test
	public void testFindFrameshiftAndNonsenseMutationsInGene() {

		ArrayList<String> variantClassifications = new ArrayList<String>(Arrays.asList("Frame_Shift_Del","Frame_Shift_Ins","Nonsense_Mutation"));
		List<Mutation> mutations = mutationService.findFrameshiftAndNonsenseMutationsInGene(variantClassifications, "EZH2", 735);
		assertEquals(19, mutations.size());
	
		mutations = mutationService.findFrameshiftAndNonsenseMutationsInGene(variantClassifications, "CXCR4", 338);
		assertEquals(126, mutations.size());
	}

	@Test
	public void testGetUniquePatientCount() {

		
		Mutation mutation1 = new Mutation();
		mutation1.setPatient("p1");
		Mutation mutation2 = new Mutation();
		mutation2.setPatient("p2");
		Mutation mutation3 = new Mutation();
		mutation3.setPatient("p3");
		Mutation mutation4 = new Mutation();
		mutation4.setPatient("p4");
		Mutation mutation5 = new Mutation();
		mutation5.setPatient("p4");
		
		List<Mutation> mutations = new ArrayList<Mutation>();
		mutations.add(mutation1);
		mutations.add(mutation2);
		mutations.add(mutation3);
		mutations.add(mutation4);
		mutations.add(mutation5);
	

		assertEquals(4, mutationService.getUniquePatientCount(mutations).intValue());
	}
	
	
}