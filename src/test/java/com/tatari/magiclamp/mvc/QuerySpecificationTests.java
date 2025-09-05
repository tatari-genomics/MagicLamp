package com.tatari.magiclamp.mvc;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.tatari.magiclamp.controller.mvc.QuerySpecification;



@SpringBootTest
@RunWith(SpringRunner.class)
public class QuerySpecificationTests {

	@Test
	public void testSetGene() {
		
		QuerySpecification querySpecification = new QuerySpecification();
		querySpecification.setGene("BRAF");
		assertEquals("BRAF", querySpecification.getGene());
		querySpecification.setGene("braf");
		assertEquals("BRAF", querySpecification.getGene());
		querySpecification.setGene("Braf");
		assertEquals("BRAF", querySpecification.getGene());
	}
	
	@Test
	public void testSetHgvs() {

		QuerySpecification querySpecification = new QuerySpecification();
		querySpecification.setHgvs("p.(Asp594Asn)");
		assertEquals("p.D594N", querySpecification.getHgvsQueryString());
		querySpecification.setHgvs("p.Asp594Asn");
		assertEquals("p.D594N", querySpecification.getHgvsQueryString());
		querySpecification.setHgvs("p.D594N");
		assertEquals("p.D594N", querySpecification.getHgvsQueryString());
		querySpecification.setHgvs("p.(Arg594Ala)");
		assertEquals("p.R594A", querySpecification.getHgvsQueryString());
		querySpecification.setHgvs("p.(Cys594Glu)");
		assertEquals("p.C594E", querySpecification.getHgvsQueryString());
		querySpecification.setHgvs("p.(Gln594Gly)");
		assertEquals("p.Q594G", querySpecification.getHgvsQueryString());
		querySpecification.setHgvs("p.(His594Ile)");
		assertEquals("p.H594I", querySpecification.getHgvsQueryString());
		querySpecification.setHgvs("p.(Leu594Lys)");
		assertEquals("p.L594K", querySpecification.getHgvsQueryString());
		querySpecification.setHgvs("p.(Met594Phe)");
		assertEquals("p.M594F", querySpecification.getHgvsQueryString());
		querySpecification.setHgvs("p.(Pro594Ser)");
		assertEquals("p.P594S", querySpecification.getHgvsQueryString());
		querySpecification.setHgvs("p.(Thr594Trp)");
		assertEquals("p.T594W", querySpecification.getHgvsQueryString());
		querySpecification.setHgvs("p.(Tyr594Vat)");
		assertEquals("p.Y594Vat", querySpecification.getHgvsQueryString());
		querySpecification.setHgvs("p.(Tyr594Val)");
		assertEquals("p.Y594V", querySpecification.getHgvsQueryString());
		querySpecification.setHgvs("p.(Y594Val)");
		assertEquals("p.Y594V", querySpecification.getHgvsQueryString());
		querySpecification.setHgvs("c.1780G>A");
		assertEquals("c.1780G>A", querySpecification.getHgvsQueryString());
		
		
		querySpecification = new QuerySpecification();
		querySpecification.setHgvs(null);

		
		assertTrue(querySpecification.getHgvs() == null);
		assertTrue(querySpecification.getHgvsQueryString() == null);
		querySpecification.setHgvs("");
		assertTrue(querySpecification.getHgvs().isEmpty());
		assertTrue(querySpecification.getHgvsQueryString() == null);
		
		querySpecification = new QuerySpecification();
		querySpecification.setHgvs("g.blah");
		assertEquals("g.blah", querySpecification.getHgvs());
		assertTrue(querySpecification.getHgvsQueryString() == null);
		
	}
}