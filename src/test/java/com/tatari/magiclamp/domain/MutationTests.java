package com.tatari.magiclamp.domain;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;



@SpringBootTest
@RunWith(SpringRunner.class)
public class MutationTests {


	
	
	@Test
	public void testGetKeyForDuplicateRemovalMapBasedOnHgvsc() {

		Mutation mutation1 = new Mutation();
		mutation1.setPatient("p1");
		mutation1.setHgvsc("c.2206dup");
		assertEquals("p1:c.2206dup", mutation1.getKeyForDuplicateRemovalMapBasedOnHgvsc());
	}
	
	@Test
	public void testGetKeyForDuplicateRemovalMapBasedOnHgvsp() {

		Mutation mutation1 = new Mutation();
		mutation1.setPatient("p1");
		mutation1.setHgvsp("p.Y736Lfs*22");
		assertEquals("p1:p.Y736Lfs*22", mutation1.getKeyForDuplicateRemovalMapBasedOnHgvsp());
	}
	
	@Test
	public void testIsPrimary() {

		Mutation mutation1 = new Mutation();
		assertFalse(mutation1.isPrimary());
		mutation1.setSampleType("Unspecified");
		assertFalse(mutation1.isPrimary());
		mutation1.setSampleType("Primary");
		assertTrue(mutation1.isPrimary());

	}
	
	@Test
	public void testHasOncotreeCode() {

		Mutation mutation1 = new Mutation();
		assertFalse(mutation1.hasOncotreeCode());
		mutation1.setOncotreeCode("UNKNOWN");
		assertFalse(mutation1.hasOncotreeCode());
		mutation1.setOncotreeCode("LUAD");
		assertTrue(mutation1.hasOncotreeCode());

	}
	
	@Test
	public void testGetProtposAsString() {

		Mutation mutation1 = new Mutation();
		assertEquals("", mutation1.getProtposAsString());
		mutation1.setProtpos(237);
		assertEquals("237", mutation1.getProtposAsString());

	}
	
	
	
	@Test
	public void shouldTestIsMoreRecentThan() {

		Mutation mutation1 = new Mutation();
		mutation1.setAge("51");
		Mutation mutation2 = new Mutation();
		mutation2.setAge("51");
		assertFalse(mutation1.isMoreRecentThan(mutation2));
		
		mutation1.setAge("50");
		assertFalse(mutation1.isMoreRecentThan(mutation2));
		
		mutation1.setAge("52");
		assertTrue(mutation1.isMoreRecentThan(mutation2));
		
		mutation1.setAge("<18");
		assertFalse(mutation1.isMoreRecentThan(mutation2));
		
		mutation1.setAge(">89");
		assertTrue(mutation1.isMoreRecentThan(mutation2));
		
		mutation1.setAge("Unknown");
		assertFalse(mutation1.isMoreRecentThan(mutation2));
		
		mutation2.setAge("Unknown");
		assertFalse(mutation1.isMoreRecentThan(mutation2));
		
		mutation1.setAge(">89");
		mutation2.setAge(">89");
		assertFalse(mutation1.isMoreRecentThan(mutation2));
		
		mutation1.setAge("<18");
		mutation2.setAge("<18");
		assertFalse(mutation1.isMoreRecentThan(mutation2));
	}
	
	
	@Test
	public void shouldTestInframeDeletionMatchesOrIsSmaller() {


		Mutation mutation = new Mutation();
		assertFalse(mutation.inframeDeletionMatchesOrIsSmaller("p.Y381_V386del"));
		assertFalse(mutation.inframeDeletionMatchesOrIsSmaller("c.5039_5041del"));
		mutation.setHgvsp("p.Y381_V386del");		
		assertTrue(mutation.inframeDeletionMatchesOrIsSmaller("p.Y381_V386del"));		
		mutation.setHgvsp("p.Y381_V385delinsF");
		assertTrue(mutation.inframeDeletionMatchesOrIsSmaller("p.Y381_V386del"));
		mutation.setHgvsp("p.Y381_V386del");
		assertTrue(mutation.inframeDeletionMatchesOrIsSmaller("p.Y381_V386del"));
		mutation.setHgvsp("p.Y381_V385delinsF");
		assertTrue(mutation.inframeDeletionMatchesOrIsSmaller("p.Y381_V386del"));
		mutation.setHgvsp("p.Y381del");
		assertTrue(mutation.inframeDeletionMatchesOrIsSmaller("p.Y381_V386del"));
		mutation.setHgvsp("p.Y381_V386delinsF");
		assertFalse(mutation.inframeDeletionMatchesOrIsSmaller("p.Y381_V386del"));
		mutation.setHgvsp("p.Y381_V387del");
		assertFalse(mutation.inframeDeletionMatchesOrIsSmaller("p.Y381_V386del"));
		mutation.setHgvsp("p.Y380_Y381del");
		assertFalse(mutation.inframeDeletionMatchesOrIsSmaller("p.Y381_V386del"));
		mutation.setHgvsc("c.5039_5041del");
		assertTrue(mutation.inframeDeletionMatchesOrIsSmaller("c.5039_5041del"));
		mutation.setHgvsc("c.5039_5040del");
		assertTrue(mutation.inframeDeletionMatchesOrIsSmaller("c.5039_5041del"));
		mutation.setHgvsc("c.blah");
		assertFalse(mutation.inframeDeletionMatchesOrIsSmaller("c.5039_5041del"));
	}

}