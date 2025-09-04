package com.tatari.magiclamp.report;

import java.util.List;

import com.tatari.magiclamp.domain.Mutation;


public class MutationReport extends BaseReport implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	
	private static String NA = "Not indicated";
	private List<Mutation> mutationsMatched;
	private String gene;
	private String consequenceCategory;
	private List<String> consequences;
	private Integer startCodon;
	private String hgvs;
	private String hgvsQueryTerm;
	private Integer duplicates;
	private Integer matches;
	private Integer uniquePatients;
	private Integer totalMatches; // including duplicates
	String duplicationParameter;

	public Integer getUniquePatients() {
		return uniquePatients;
	}


	public void setUniquePatients(Integer uniquePatients) {
		this.uniquePatients = uniquePatients;
	}


	public MutationReport() {
		super();
	}

	
	public MutationReport(String consequenceCategory, List<String> consequences, String gene, Integer startCodon, String hgvs,  String hgvsQueryTerm) {
		super();
		this.gene = gene;
		this.consequenceCategory = consequenceCategory;
		this.consequences = consequences;
		this.startCodon = startCodon;
		this.hgvs = hgvs;
		this.hgvsQueryTerm = hgvsQueryTerm;
	}

	public String getDuplicationParameter() {
		return duplicationParameter;
	}


	public void setDuplicationParameter(String duplicationParameter) {
		this.duplicationParameter = duplicationParameter;
	}


	public Integer getTotalMatches() {
		return totalMatches;
	}


	public void setTotalMatches(Integer totalMatches) {
		this.totalMatches = totalMatches;
	}


	public Integer getDuplicates() {
		return duplicates;
	}


	public void setDuplicates(Integer duplicates) {
		this.duplicates = duplicates;
	}


	public Integer getMatches() {
		return matches;
	}


	public void setMatches(Integer matches) {
		this.matches = matches;
	}

	public List<Mutation> getMutationsMatched() {
		return mutationsMatched;
	}


	public void setMutationsMatched(List<Mutation> mutationsMatched) {
		this.mutationsMatched = mutationsMatched;
	}


	public List<String> getConsequences() {
		return consequences;
	}


	public void setConsequences(List<String> consequences) {
		this.consequences = consequences;
	}

	public String getHgvsAsString() {
		
		return hgvs != null && !hgvs.isEmpty() && !hgvs.isBlank() ? hgvs + " / " + hgvsQueryTerm: NA;
	}

	public String getGene() {
		return gene;
	}



	public String getConsequenceCategory() {
		return consequenceCategory;
	}



	public void setConsequenceCategory(String consequenceCategory) {
		this.consequenceCategory = consequenceCategory;
	}



	public Integer getStartCodon() {
		return startCodon;
	}
	
	public String getStartCodonAsString() {
		
		return startCodon != null ? startCodon.toString() : NA;
	}

	public void setStartCodon(Integer startCodon) {
		this.startCodon = startCodon;
	}


	public void setGene(String gene) {
		this.gene = gene;
	}


	public String getPrimarySearchTerm() {
		
		if(startCodon != null) return "codon"+startCodon;
		if(hgvs != null) return hgvsQueryTerm;
		return "NA";
	}


	
}
