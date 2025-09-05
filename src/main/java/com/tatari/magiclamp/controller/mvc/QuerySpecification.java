package com.tatari.magiclamp.controller.mvc;

import java.util.List;

import jakarta.validation.constraints.NotNull;

public class QuerySpecification {

	@NotNull
	private String consequenceCategory;

	@NotNull
	private String gene;

	private String hgvs;

	private String duplicationParameter;

	private String hgvsQueryString;

	private Integer protposStart;

	private List<String> consequences;

	public QuerySpecification() {
		super();

		duplicationParameter = "none";
	}

	public List<String> getConsequences() {
		return consequences;
	}

	public void setConsequences(List<String> consequences) {
		this.consequences = consequences;
	}

	public String getDuplicationParameter() {
		return duplicationParameter;
	}

	public void setDuplicationParameter(String duplicationParameter) {
		this.duplicationParameter = duplicationParameter;
	}

	public void setHgvs(String hgvs) {
		this.hgvs = hgvs;
		if (hgvs != null && !hgvs.isEmpty()) {

			if (hgvs.startsWith("p.")) {
				String modifiedHgvsp = hgvs;

				if (hgvs.contains("(")) {
					modifiedHgvsp = modifiedHgvsp.replace("(", "");
				}
				if (hgvs.contains(")")) {
					modifiedHgvsp = modifiedHgvsp.replace(")", "");
				}
				if (hgvs.contains("Ala")) {
					modifiedHgvsp = modifiedHgvsp.replace("Ala", "A");
				}
				if (hgvs.contains("Cys")) {
					modifiedHgvsp = modifiedHgvsp.replace("Cys", "C");
				}
				if (hgvs.contains("Asp")) {
					modifiedHgvsp = modifiedHgvsp.replace("Asp", "D");
				}
				if (hgvs.contains("Glu")) {
					modifiedHgvsp = modifiedHgvsp.replace("Glu", "E");
				}
				if (hgvs.contains("Phe")) {
					modifiedHgvsp = modifiedHgvsp.replace("Phe", "F");
				}
				if (hgvs.contains("Gly")) {
					modifiedHgvsp = modifiedHgvsp.replace("Gly", "G");
				}
				if (hgvs.contains("His")) {
					modifiedHgvsp = modifiedHgvsp.replace("His", "H");
				}
				if (hgvs.contains("Ile")) {
					modifiedHgvsp = modifiedHgvsp.replace("Ile", "I");
				}
				if (hgvs.contains("Lys")) {
					modifiedHgvsp = modifiedHgvsp.replace("Lys", "K");
				}
				if (hgvs.contains("Leu")) {
					modifiedHgvsp = modifiedHgvsp.replace("Leu", "L");
				}
				if (hgvs.contains("Met")) {
					modifiedHgvsp = modifiedHgvsp.replace("Met", "M");
				}
				if (hgvs.contains("Asn")) {
					modifiedHgvsp = modifiedHgvsp.replace("Asn", "N");
				}
				if (hgvs.contains("Pro")) {
					modifiedHgvsp = modifiedHgvsp.replace("Pro", "P");
				}
				if (hgvs.contains("Gln")) {
					modifiedHgvsp = modifiedHgvsp.replace("Gln", "Q");
				}
				if (hgvs.contains("Arg")) {
					modifiedHgvsp = modifiedHgvsp.replace("Arg", "R");
				}
				if (hgvs.contains("Ser")) {
					modifiedHgvsp = modifiedHgvsp.replace("Ser", "S");
				}
				if (hgvs.contains("Thr")) {
					modifiedHgvsp = modifiedHgvsp.replace("Thr", "T");
				}
				if (hgvs.contains("Val")) {
					modifiedHgvsp = modifiedHgvsp.replace("Val", "V");
				}
				if (hgvs.contains("Trp")) {
					modifiedHgvsp = modifiedHgvsp.replace("Trp", "W");
				}
				if (hgvs.contains("Tyr")) {
					modifiedHgvsp = modifiedHgvsp.replace("Tyr", "Y");
				}

				hgvsQueryString = modifiedHgvsp;
			} else if (hgvs.startsWith("c.")) {

				hgvsQueryString = hgvs;
			}

		}
	}

	public String getHgvsQueryString() {
		return hgvsQueryString;
	}

	public String getHgvs() {
		return hgvs;
	}

	public String getConsequenceCategory() {
		return consequenceCategory;
	}

	public void setConsequenceCategory(String consequenceCategory) {
		this.consequenceCategory = consequenceCategory;
	}

	public String getGene() {
		return gene;
	}

	public void setGene(String gene) {
		this.gene = gene.toUpperCase();
	}

	public Integer getProtposStart() {
		return protposStart;
	}

	public void setProtposStart(Integer protposStart) {
		this.protposStart = protposStart;
	}
}
