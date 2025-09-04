package com.tatari.magiclamp.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.tatari.magiclamp.domain.Mutation;
import com.tatari.magiclamp.exception.InvalidInputException;



@SpringBootTest
@RunWith(SpringRunner.class)
public class DuplicationServiceTests {

	@Autowired protected DuplicationService duplicationService;
	@Autowired protected MutationService mutationService;
	
	@Test
	public void shouldRemoveDuplicates() throws InvalidInputException {

		
		/**
		 * Patient p1 has 3 samples: a primary, a metastatic and one where the info is not available.
		 * There are 5 G12D entries for patient p1 but only 1 should be counted.
		 * The KRAS entry selected should be the primary sample s1. s3 is first but should be trumped by s2 with a known oncotree code.
		 * Then s2 should be trumped by the primary sample s1. Of the two primary sample entries, although they have a different 
		 * genomic change they should only be counted once. The entry selected should be the first with hgvsc ENST00000256078.4:c.35G>A
		 * Patient p2 has 1 sample.
		 */
		Mutation sample3 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p1", "p1-s3", "UNKNOWN", "Not Collected","18");
		//duplication as its the same patient,gene,consequence and protein change but a different sample
		Mutation sample3_dup1 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p1", "p1-s2", "LUAD", "Metastasis","18");
		//duplication as its the same patient,gene,consequence and protein change but a different sample
		Mutation sample3_dup2 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p1", "p1-s1", "COADREAD", "Primary","18");
		//duplication as its the same patient,gene,consequence and protein change but a different genomic change
		Mutation sample3_dup3 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35delinsA", "p.G12D", "p1", "p1-s2", "LUAD", "Metastasis","18");
		//duplication as its the same patient,gene,consequence and protein change but a different genomic change
		Mutation sample3_dup4 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35delinsA", "p.G12D", "p1", "p1-s1", "COADREAD", "Primary","18");
		//unique as its a different patient
		Mutation sample4 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p2", "p2-s1", "CUP", "Unspecified","18");
		
		
		List<Mutation> mutations = new ArrayList<Mutation>();
		mutations.add(sample3);
		mutations.add(sample3_dup1);
		mutations.add(sample3_dup2);
		mutations.add(sample3_dup3);
		mutations.add(sample3_dup4);
		mutations.add(sample4);

		List<Mutation> nonDuplicatedMutations = duplicationService.removeAndAnnotateDuplicates(mutations, "none");
		assertEquals(2, nonDuplicatedMutations.size());
		
	
		assertEquals("p1", nonDuplicatedMutations.get(0).getPatient());
		assertEquals("p1-s1", nonDuplicatedMutations.get(0).getSample());
		assertEquals("KRAS", nonDuplicatedMutations.get(0).getGene());
		assertEquals("Primary", nonDuplicatedMutations.get(0).getSampleType());
		assertEquals("ENST00000256078.4:c.35G>A", nonDuplicatedMutations.get(0).getHgvsc());
		assertEquals("COADREAD", nonDuplicatedMutations.get(0).getOncotreeCode());
		
		assertEquals("p2", nonDuplicatedMutations.get(1).getPatient());
		assertEquals("p2-s1", nonDuplicatedMutations.get(1).getSample());
		assertEquals("KRAS", nonDuplicatedMutations.get(1).getGene());
		assertEquals("Unspecified", nonDuplicatedMutations.get(1).getSampleType());
		assertEquals("ENST00000256078.4:c.35G>A", nonDuplicatedMutations.get(1).getHgvsc());
		assertEquals("CUP", nonDuplicatedMutations.get(1).getOncotreeCode());
		

		
		assertTrue(sample3.isDuplicate());
		assertTrue(sample3_dup1.isDuplicate());
		assertTrue(sample3_dup2.isDuplicate());
		assertTrue(sample3_dup3.isDuplicate());
		assertTrue(sample3_dup4.isDuplicate());
		assertFalse(sample4.isDuplicate());

		
		
		
		/**
		 * Patient p1 has 3 samples: 2 primary, and a metastatic one.
		 * There are 5 G12D entries for patient p1 but only 1 should be counted.
		 * The KRAS entry selected should be the primary sample s3. s1 is first but should be trumped by s3 as its more recent.
		 */

		sample3 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p1", "p1-s1", "COADREAD", "Primary","50");
		//duplication as its the same patient,gene,consequence and protein change but a different sample
		sample3_dup1 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p1", "p1-s2", "LUAD", "Metastasis","50");
		//duplication as its the same patient,gene,consequence and protein change but a different sample, but is more recent so should be picked
		sample3_dup2 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p1", "p1-s3", "COADREAD", "Primary","51");
		//duplication as its the same patient,gene,consequence and protein change but a different genomic change
		sample3_dup3 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35delinsA", "p.G12D", "p1", "p1-s2", "LUAD", "Metastasis","51");
		//duplication as its the same patient,gene,consequence and protein change but a different genomic change
		sample3_dup4 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35delinsA", "p.G12D", "p1", "p1-s3", "COADREAD", "Primary","51");
		//unique as its a different patient
		sample4 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p2", "p2-s1", "CUP", "Unspecified","18");
		//unique as its a different protein change at the same codon due to different genomic change

		mutations = new ArrayList<Mutation>();

		mutations.add(sample3);
		mutations.add(sample3_dup1);
		mutations.add(sample3_dup2);
		mutations.add(sample3_dup3);
		mutations.add(sample3_dup4);
		mutations.add(sample4);

		nonDuplicatedMutations = duplicationService.removeAndAnnotateDuplicates(mutations, "none");
		assertEquals(2, nonDuplicatedMutations.size());
		
		
		assertEquals("p1", nonDuplicatedMutations.get(0).getPatient());
		assertEquals("p1-s3", nonDuplicatedMutations.get(0).getSample());
		assertEquals("KRAS", nonDuplicatedMutations.get(0).getGene());
		assertEquals("Primary", nonDuplicatedMutations.get(0).getSampleType());
		assertEquals("ENST00000256078.4:c.35G>A", nonDuplicatedMutations.get(0).getHgvsc());
		assertEquals("COADREAD", nonDuplicatedMutations.get(0).getOncotreeCode());
		assertEquals("51", nonDuplicatedMutations.get(0).getAge());
		
		assertEquals("p2", nonDuplicatedMutations.get(1).getPatient());
		assertEquals("p2-s1", nonDuplicatedMutations.get(1).getSample());
		assertEquals("KRAS", nonDuplicatedMutations.get(1).getGene());
		assertEquals("Unspecified", nonDuplicatedMutations.get(1).getSampleType());
		assertEquals("ENST00000256078.4:c.35G>A", nonDuplicatedMutations.get(1).getHgvsc());
		assertEquals("CUP", nonDuplicatedMutations.get(1).getOncotreeCode());
		
		

		assertTrue(sample3.isDuplicate());
		assertTrue(sample3_dup1.isDuplicate());
		assertTrue(sample3_dup2.isDuplicate());
		assertTrue(sample3_dup3.isDuplicate());
		assertTrue(sample3_dup4.isDuplicate());
		assertFalse(sample4.isDuplicate());

		

		/**
		 * Patient p1 has 3 samples: 2 primary, and a metastatic one.
		 * There are 5 G12D entries for patient p1 but only 1 should be counted.
		 * The KRAS entry selected should be the primary sample s1. s1 is first and should be trumped by s3 as they are the same age.
		 */

		sample3 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p1", "p1-s1", "COADREAD", "Primary","51");
		//duplication as its the same patient,gene,consequence and protein change but a different sample and although more recent is not a primary
		sample3_dup1 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p1", "p1-s2", "LUAD", "Metastasis","52");
		//duplication as its the same patient,gene,consequence and protein change but a different sample, but not more recent so should NOT be picked
		sample3_dup2 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p1", "p1-s3", "COADREAD", "Primary","51");
		//duplication as its the same patient,gene,consequence and protein change but a different genomic change and although more recent is not a primary
		sample3_dup3 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35delinsA", "p.G12D", "p1", "p1-s2", "LUAD", "Metastasis","52");
		//duplication as its the same patient,gene,consequence and protein change but a different genomic change
		sample3_dup4 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35delinsA", "p.G12D", "p1", "p1-s3", "COADREAD", "Primary","51");
		//unique as its a different patient
		sample4 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p2", "p2-s1", "CUP", "Unspecified","18");
			
		
		mutations = new ArrayList<Mutation>();

		mutations.add(sample3);
		mutations.add(sample3_dup1);
		mutations.add(sample3_dup2);
		mutations.add(sample3_dup3);
		mutations.add(sample3_dup4);
		mutations.add(sample4);
		nonDuplicatedMutations = duplicationService.removeAndAnnotateDuplicates(mutations, "none");
		assertEquals(2, nonDuplicatedMutations.size());
		
		
		assertEquals("p1", nonDuplicatedMutations.get(0).getPatient());
		assertEquals("p1-s1", nonDuplicatedMutations.get(0).getSample());
		assertEquals("KRAS", nonDuplicatedMutations.get(0).getGene());
		assertEquals("Primary", nonDuplicatedMutations.get(0).getSampleType());
		assertEquals("ENST00000256078.4:c.35G>A", nonDuplicatedMutations.get(0).getHgvsc());
		assertEquals("COADREAD", nonDuplicatedMutations.get(0).getOncotreeCode());
		assertEquals("51", nonDuplicatedMutations.get(0).getAge());
		
		assertEquals("p2", nonDuplicatedMutations.get(1).getPatient());
		assertEquals("p2-s1", nonDuplicatedMutations.get(1).getSample());
		assertEquals("KRAS", nonDuplicatedMutations.get(1).getGene());
		assertEquals("Unspecified", nonDuplicatedMutations.get(1).getSampleType());
		assertEquals("ENST00000256078.4:c.35G>A", nonDuplicatedMutations.get(1).getHgvsc());
		assertEquals("CUP", nonDuplicatedMutations.get(1).getOncotreeCode());
		
		

		assertTrue(sample3.isDuplicate());
		assertTrue(sample3_dup1.isDuplicate());
		assertTrue(sample3_dup2.isDuplicate());
		assertTrue(sample3_dup3.isDuplicate());
		assertTrue(sample3_dup4.isDuplicate());
		assertFalse(sample4.isDuplicate());

		
		
		/**
		 * Patient p1 has 2 metastatic samples and one not specified.
		 * There are 7 G12D entries for patient p1 but only 3 should be counted: one in NRAS, one in HRAS and one of the five in KRAS.
		 * The KRAS entry selected should be the most recent metastatic sample s3.
		 */

		//unique as its a different gene
		sample3 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p1", "p1-s1", "Unspecified", "Metastasis","50");
		//duplication as its the same patient,gene,consequence and protein change but a different sample and although more recent is not a primary
		sample3_dup1 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p1", "p1-s2", "LUAD", "Metastasis","51");
		//duplication as its the same patient,gene,consequence and protein change but a different sample, but not more recent so should NOT be picked
		sample3_dup2 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p1", "p1-s3", "COADREAD", "Metastasis","53");
		//duplication as its the same patient,gene,consequence and protein change but a different genomic change and although more recent is not a primary
		sample3_dup3 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35delinsA", "p.G12D", "p1", "p1-s2", "LUAD", "Metastasis","51");
		//duplication as its the same patient,gene,consequence and protein change but a different genomic change
		sample3_dup4 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35delinsA", "p.G12D", "p1", "p1-s3", "COADREAD", "Metastasis","53");
		//unique as its a different patient
		sample4 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p2", "p2-s1", "CUP", "Unspecified","18");

		mutations = new ArrayList<Mutation>();

		mutations.add(sample3);
		mutations.add(sample3_dup1);
		mutations.add(sample3_dup2);
		mutations.add(sample3_dup3);
		mutations.add(sample3_dup4);
		mutations.add(sample4);

		nonDuplicatedMutations = duplicationService.removeAndAnnotateDuplicates(mutations, "none");
		assertEquals(2, nonDuplicatedMutations.size());
		
		
		assertEquals("p1", nonDuplicatedMutations.get(0).getPatient());
		assertEquals("p1-s3", nonDuplicatedMutations.get(0).getSample());
		assertEquals("KRAS", nonDuplicatedMutations.get(0).getGene());
		assertEquals("Metastasis", nonDuplicatedMutations.get(0).getSampleType());
		assertEquals("ENST00000256078.4:c.35G>A", nonDuplicatedMutations.get(0).getHgvsc());
		assertEquals("COADREAD", nonDuplicatedMutations.get(0).getOncotreeCode());
		assertEquals("53", nonDuplicatedMutations.get(0).getAge());
		
		assertEquals("p2", nonDuplicatedMutations.get(1).getPatient());
		assertEquals("p2-s1", nonDuplicatedMutations.get(1).getSample());
		assertEquals("KRAS", nonDuplicatedMutations.get(1).getGene());
		assertEquals("Unspecified", nonDuplicatedMutations.get(1).getSampleType());
		assertEquals("ENST00000256078.4:c.35G>A", nonDuplicatedMutations.get(1).getHgvsc());
		assertEquals("CUP", nonDuplicatedMutations.get(1).getOncotreeCode());
		

		assertTrue(sample3.isDuplicate());
		assertTrue(sample3_dup1.isDuplicate());
		assertTrue(sample3_dup2.isDuplicate());
		assertTrue(sample3_dup3.isDuplicate());
		assertTrue(sample3_dup4.isDuplicate());
		assertFalse(sample4.isDuplicate());

		
		/**
		 * Patient p1 has 3 primary samples.
		 * There are 7 G12D entries for patient p1 but only 3 should be counted: one in NRAS, one in HRAS and one of the five in KRAS.
		 * The KRAS entry selected should be the most recent primary sample s2.
		 */

		//unique as its a different gene
		sample3 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p1", "p1-s1", "Unspecified", "Primary","50");
		//duplication as its the same patient,gene,consequence and protein change but a different sample and although more recent is not a primary
		sample3_dup1 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p1", "p1-s2", "LUAD", "Primary","54");
		//duplication as its the same patient,gene,consequence and protein change but a different sample, but not more recent so should NOT be picked
		sample3_dup2 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p1", "p1-s3", "COADREAD", "Primary","53");
		//duplication as its the same patient,gene,consequence and protein change but a different genomic change and although more recent is not a primary
		sample3_dup3 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35delinsA", "p.G12D", "p1", "p1-s2", "LUAD", "Primary","54");
		//duplication as its the same patient,gene,consequence and protein change but a different genomic change
		sample3_dup4 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35delinsA", "p.G12D", "p1", "p1-s3", "COADREAD", "Primary","53");
		//unique as its a different patient
		sample4 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p2", "p2-s1", "CUP", "Unspecified","18");
		
		
		mutations = new ArrayList<Mutation>();

		mutations.add(sample3);
		mutations.add(sample3_dup1);
		mutations.add(sample3_dup2);
		mutations.add(sample3_dup3);
		mutations.add(sample3_dup4);
		mutations.add(sample4);

		nonDuplicatedMutations = duplicationService.removeAndAnnotateDuplicates(mutations, "none");
		assertEquals(2, nonDuplicatedMutations.size());
		
		
		assertEquals("p1", nonDuplicatedMutations.get(0).getPatient());
		assertEquals("p1-s2", nonDuplicatedMutations.get(0).getSample());
		assertEquals("KRAS", nonDuplicatedMutations.get(0).getGene());
		assertEquals("Primary", nonDuplicatedMutations.get(0).getSampleType());
		assertEquals("ENST00000256078.4:c.35G>A", nonDuplicatedMutations.get(0).getHgvsc());
		assertEquals("LUAD", nonDuplicatedMutations.get(0).getOncotreeCode());
		assertEquals("54", nonDuplicatedMutations.get(0).getAge());
		
		assertEquals("p2", nonDuplicatedMutations.get(1).getPatient());
		assertEquals("p2-s1", nonDuplicatedMutations.get(1).getSample());
		assertEquals("KRAS", nonDuplicatedMutations.get(1).getGene());
		assertEquals("Unspecified", nonDuplicatedMutations.get(1).getSampleType());
		assertEquals("ENST00000256078.4:c.35G>A", nonDuplicatedMutations.get(1).getHgvsc());
		assertEquals("CUP", nonDuplicatedMutations.get(1).getOncotreeCode());

		

		assertTrue(sample3.isDuplicate());
		assertTrue(sample3_dup1.isDuplicate());
		assertTrue(sample3_dup2.isDuplicate());
		assertTrue(sample3_dup3.isDuplicate());
		assertTrue(sample3_dup4.isDuplicate());

		
		/**
		 * Patient p1 has 3 primary samples.
		 * There are 7 G12D entries for patient p1 but only 3 should be counted: one in NRAS, one in HRAS and one of the five in KRAS.
		 * The KRAS entry selected should be the most recent primary sample with a known cancer type s3.
		 */

		sample3 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p1", "p1-s1", "Unspecified", "UNKNOWN","50");
		//duplication as its the same patient,gene,consequence and protein change but a different sample and although more recent is not a primary
		sample3_dup1 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p1", "p1-s2", "UNKNOWN", "Primary","54");
		//duplication as its the same patient,gene,consequence and protein change but a different sample, but not more recent so should NOT be picked
		sample3_dup2 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p1", "p1-s3", "COADREAD", "Primary","53");
		//duplication as its the same patient,gene,consequence and protein change but a different genomic change and although more recent is not a primary
		sample3_dup3 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35delinsA", "p.G12D", "p1", "p1-s2", "UNKNOWN", "Primary","54");
		//duplication as its the same patient,gene,consequence and protein change but a different genomic change
		sample3_dup4 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35delinsA", "p.G12D", "p1", "p1-s3", "COADREAD", "Primary","53");
		//unique as its a different patient
		sample4 = new Mutation("KRAS", "missense_variant", "ENST00000256078.4:c.35G>A", "p.G12D", "p2", "p2-s1", "CUP", "Unspecified","18");
		
		
		mutations = new ArrayList<Mutation>();

		mutations.add(sample3);
		mutations.add(sample3_dup1);
		mutations.add(sample3_dup2);
		mutations.add(sample3_dup3);
		mutations.add(sample3_dup4);
		mutations.add(sample4);

		nonDuplicatedMutations = duplicationService.removeAndAnnotateDuplicates(mutations, "none");
		assertEquals(2, nonDuplicatedMutations.size());
		
		
		assertEquals("p1", nonDuplicatedMutations.get(0).getPatient());
		assertEquals("p1-s3", nonDuplicatedMutations.get(0).getSample());
		assertEquals("KRAS", nonDuplicatedMutations.get(0).getGene());
		assertEquals("Primary", nonDuplicatedMutations.get(0).getSampleType());
		assertEquals("ENST00000256078.4:c.35G>A", nonDuplicatedMutations.get(0).getHgvsc());
		assertEquals("COADREAD", nonDuplicatedMutations.get(0).getOncotreeCode());
		assertEquals("53", nonDuplicatedMutations.get(0).getAge());
		
		assertEquals("p2", nonDuplicatedMutations.get(1).getPatient());
		assertEquals("p2-s1", nonDuplicatedMutations.get(1).getSample());
		assertEquals("KRAS", nonDuplicatedMutations.get(1).getGene());
		assertEquals("Unspecified", nonDuplicatedMutations.get(1).getSampleType());
		assertEquals("ENST00000256078.4:c.35G>A", nonDuplicatedMutations.get(1).getHgvsc());
		assertEquals("CUP", nonDuplicatedMutations.get(1).getOncotreeCode());

		
		assertTrue(sample3.isDuplicate());
		assertTrue(sample3_dup1.isDuplicate());
		assertTrue(sample3_dup2.isDuplicate());
		assertTrue(sample3_dup3.isDuplicate());
		assertTrue(sample3_dup4.isDuplicate());
		assertFalse(sample4.isDuplicate());

		
		/**
		 * Patient p3 has 5 samples: a primary, and 4 metastatic .
		 * There are 5 ENST00000371953.3:c.801+1G>A entries for patient p3 but only 1 should be counted.
		 * The entry selected should be the primary sample s3. 
		 */

		//unique as its a different patient
		sample3 = new Mutation("PTEN", "splice_donor_variant", "ENST00000371953.3:c.801+1G>A", "p.X267_splice", "p3", "p3-s1", "UNKNOWN", "Metastasis","18");
		//duplication as its the same patient and genomic change
		sample3_dup1 = new Mutation("PTEN", "splice_donor_variant", "ENST00000371953.3:c.801+1G>A", "p.X267_splice", "p3", "p3-s2", "LUAD", "Metastasis","18");
		//duplication as its the same patient and genomic change
		sample3_dup2 = new Mutation("PTEN", "splice_donor_variant", "ENST00000371953.3:c.801+1G>A", "p.X267_splice", "p3", "p3-s3", "UEC", "Primary","18");
		//duplication as its the same patient and genomic change
		sample3_dup3 = new Mutation("PTEN", "splice_donor_variant", "ENST00000371953.3:c.801+1G>A", "p.X267_splice", "p3", "p3-s4", "LUAD", "Metastasis","18");
		//duplication as its the same patient and genomic change
		sample3_dup4 = new Mutation("PTEN", "splice_donor_variant", "ENST00000371953.3:c.801+1G>A", "p.X267_splice", "p3", "p3-s5", "COADREAD", "Metastasis","18");
		//unique as its a different patient
		sample4 = new Mutation("PTEN", "splice_donor_variant", "ENST00000371953.3:c.801+1G>A", "p.X267_splice", "p4", "p4-s1", "CUP", "Unspecified","18");
		
		
		mutations = new ArrayList<Mutation>();

		mutations.add(sample3);
		mutations.add(sample3_dup1);
		mutations.add(sample3_dup2);
		mutations.add(sample3_dup3);
		mutations.add(sample3_dup4);
		mutations.add(sample4);
		nonDuplicatedMutations = duplicationService.removeAndAnnotateDuplicates(mutations, "none");
		assertEquals(2, nonDuplicatedMutations.size());
		
		assertEquals("p3", nonDuplicatedMutations.get(0).getPatient());
		assertEquals("p3-s3", nonDuplicatedMutations.get(0).getSample());
		assertEquals("PTEN", nonDuplicatedMutations.get(0).getGene());
		assertEquals("Primary", nonDuplicatedMutations.get(0).getSampleType());
		assertEquals("UEC", nonDuplicatedMutations.get(0).getOncotreeCode());
		
		assertEquals("p4", nonDuplicatedMutations.get(1).getPatient());
		assertEquals("p4-s1", nonDuplicatedMutations.get(1).getSample());
		assertEquals("PTEN", nonDuplicatedMutations.get(1).getGene());
		assertEquals("Unspecified", nonDuplicatedMutations.get(1).getSampleType());
		assertEquals("CUP", nonDuplicatedMutations.get(1).getOncotreeCode());
		

		assertTrue(sample3.isDuplicate());
		assertTrue(sample3_dup1.isDuplicate());
		assertTrue(sample3_dup2.isDuplicate());
		assertTrue(sample3_dup3.isDuplicate());
		assertTrue(sample3_dup4.isDuplicate());
		assertFalse(sample4.isDuplicate());
	}
	
	@Test
	public void shouldRemoveDuplicatesUsingRealData() throws InvalidInputException {
		
		ArrayList<String> variantClassifications = new ArrayList<String>(Arrays.asList("Missense_Mutation"));
		List<Mutation> mutations = mutationService.findMatchingMutationsInGeneByHgvs(variantClassifications, "SOCS1", "p.A3T");
		assertEquals(13, mutations.size());
		List<Mutation> nonDuplicatedMutations = duplicationService.removeAndAnnotateDuplicates(mutations, "none");
		assertEquals(12, nonDuplicatedMutations.size());
		
		mutations = mutationService.findMatchingMutationsInGeneByHgvs(variantClassifications, "BRAF", "p.D594N");
		assertEquals(260, mutations.size());
		nonDuplicatedMutations = duplicationService.removeAndAnnotateDuplicates(mutations, "none");
		assertEquals(242, nonDuplicatedMutations.size());
		
		variantClassifications = new ArrayList<String>(Arrays.asList("Splice_Region","Splice_Site"));
		mutations = mutationService.findMatchingMutationsInGeneByHgvs(variantClassifications, "DNMT3A", "c.1555-2A>G");
		assertEquals(7, mutations.size());
		nonDuplicatedMutations = duplicationService.removeAndAnnotateDuplicates(mutations, "none");
		assertEquals(6, nonDuplicatedMutations.size());
		
		variantClassifications = new ArrayList<String>(Arrays.asList("Frame_Shift_Del","Frame_Shift_Ins","Nonsense_Mutation"));
		mutations = mutationService.findFrameshiftAndNonsenseMutationsInGene(variantClassifications, "EZH2", 735);
		assertEquals(19, mutations.size());
		nonDuplicatedMutations = duplicationService.removeAndAnnotateDuplicates(mutations, "hgvsp");
		assertEquals(14, nonDuplicatedMutations.size());
		
		mutations = mutationService.findFrameshiftAndNonsenseMutationsInGene(variantClassifications, "EZH2", 735);
		nonDuplicatedMutations = duplicationService.removeAndAnnotateDuplicates(mutations, "hgvsc");
		assertEquals(14, nonDuplicatedMutations.size());
		
	}
	
	@Test(expected=InvalidInputException.class)
	public void shouldFailRemoveDuplicatesUsingRealData() throws InvalidInputException {
		
		ArrayList<String> variantClassifications = new ArrayList<String>(Arrays.asList("Frame_Shift_Del","Frame_Shift_Ins","Nonsense_Mutation"));
		List<Mutation> mutations = mutationService.findFrameshiftAndNonsenseMutationsInGene(variantClassifications, "EZH2", 735);
		assertEquals(19, mutations.size());
		List<Mutation> nonDuplicatedMutations = duplicationService.removeAndAnnotateDuplicates(mutations, "blah");
		assertEquals(14, nonDuplicatedMutations.size());

	}

}