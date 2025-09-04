package com.tatari.magiclamp.domain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.annotation.Id;

/**
 * This class maps to a document in the mutation collection within the GENIE
 * database. It is comprised of fields in the data_mutations_extended.txt file
 * plus data_clinical_sample.txt
 * 
 * data_mutations_extended.txt Hugo_Symbol Entrez_Gene_Id Center NCBI_Build
 * Chromosome Start_Position End_Position Strand Consequence
 * Variant_Classification Variant_Type Reference_Allele Tumor_Seq_Allele1
 * Tumor_Seq_Allele2 dbSNP_RS dbSNP_Val_Status Tumor_Sample_Barcode
 * Matched_Norm_Sample_Barcode Match_Norm_Seq_Allele1 Match_Norm_Seq_Allele2
 * Tumor_Validation_Allele Tumor_Validation_Allele2
 * Match_Norm_Validation_Allele1 Match_Norm_Validation_Allele2
 * Verification_Status Validation_Status Mutation_Status Sequencing_Phase
 * Sequence_Source Validation_Method Score BAM_File Sequencer t_ref_count
 * t_alt_count n_ref_count n_alt_count HGVSc HGVSp HGVSp_Short Transcript_ID
 * RefSeq Protein_position Codons Exon_Number gnomAD_AF gnomAD_AFR_AF
 * gnomAD_AMR_AF gnomAD_ASJ_AF gnomAD_EAS_AF gnomAD_FIN_AF gnomAD_NFE_AF
 * gnomAD_OTH_AF gnomAD_SAS_AF FILTER Polyphen_Prediction Polyphen_Score
 * SIFT_Prediction SIFT_Score SWISSPROT n_depth t_depth Annotation_Status
 * mutationInCis_Flag
 * 
 * data_clinical_sample.txt Patient Identifier Age at Which Sequencing was
 * Reported (Years) Oncotree Code Sample Type Sequence Assay ID Cancer Type
 * Cancer Type Detailed
 */
public class Mutation {

	private static Logger LOGGER = LoggerFactory.getLogger(Mutation.class);
	@Id
	private String id;
	// Hugo_Symbol
	private String gene;
	// Center
	private String center;
	// NCBI_Build e.g. GRCh37
	private String build;
	// Chromosome
	private String chromosome;
	// Start_Position
	private String start;
	// End_Position
	private String end;
	// Strand
	private String strand;
	// Consequence e.g. missense_variant
	private String consequence;
	// Consequence e.g. In_Frame_Del
	private String variantClassification;
	// Variant_Type e.g. SNP
	private String variantType;
	// Reference_Allele
	private String ref;
	// Tumor_Seq_Allele1
	private String alt1;
	// Tumor_Seq_Allele2
	private String alt2;
	// dbSNP_RS
	private String rsid;
	// Tumor_Sample_Barcode
	private String sample;
	// t_ref_count
	private String tumourRefCount;
	// t_alt_count
	private String tumourAltCount;
	// t_depth
	private String tumourTotalCount;
	// HGVSc
	private String hgvsc;
	// HGVSp_Short
	private String hgvsp;
	// Transcript_ID
	private String ensembleTranscriptId;
	// RefSeq
	private String refseq;
	// Protein_position
	private Integer protpos;
	
	// Protein_position reflecting first protein changed. Only present for Frameshift and Nonsense mutations. For 10 frameshifts without hgvsp this is the same as protpos.
	private Integer hgvspCodon;
	// Exon_Number - String type as the values can be a single value or a range of
	// values separated by '-'. It can be an empty string.
	private String exon;
	// Polyphen_Prediction
	private String polyphenPrediction;
	// SIFT_Prediction
	private String siftPrediction;

	// from data_clinical_sample.txt
	private String patient;
	// Expected Values: [Integer], <18, >89, Unknown
	// Data Description: The age of the patient at the time that the sequencing results were reported.
	private String age;
	private String oncotreeCode;
	private String sampleType;
	private String assayId;
	private String cancerType;
	private String cancerTypeDetailed;
	private String cancerTypeHighLevel;
	private String genieVersion;

	// non-persistant property for use in displaying duplicates in raw list of
	// mutations
	private boolean isDuplicate;
	private boolean isCountable;


	public Mutation() {
		isCountable = false;
		isDuplicate = false;
	}

	public Mutation(String gene, String consequence, String hgvsc, String hgvsp, String patient, String sample,
			String oncotreeCode, String sampleType, String age) {
		super();
		this.gene = gene;
		this.consequence = consequence;
		this.hgvsc = hgvsc;
		this.hgvsp = hgvsp;
		this.patient = patient;
		this.sample = sample;
		this.oncotreeCode = oncotreeCode;
		this.sampleType = sampleType;
		this.age = age;
	}

	public String getGenieVersion() {
		return genieVersion;
	}

	public void setGenieVersion(String genieVersion) {
		this.genieVersion = genieVersion;
	}

	public String getVariantClassification() {
		return variantClassification;
	}

	public void setVariantClassification(String variantClassification) {
		this.variantClassification = variantClassification;
	}

	public Integer getHgvspCodon() {
		return hgvspCodon;
	}

	public void setHgvspCodon(Integer hgvspCodon) {
		this.hgvspCodon = hgvspCodon;
	}

	public String getCancerTypeHighLevel() {
		return cancerTypeHighLevel;
	}

	public void setCancerTypeHighLevel(String cancerTypeHighLevel) {
		this.cancerTypeHighLevel = cancerTypeHighLevel;
	}

	public boolean isCountable() {
		return isCountable;
	}

	public void setCountable(boolean isCountable) {
		this.isCountable = isCountable;
	}

	public boolean isDuplicate() {
		return isDuplicate;
	}

	public void setDuplicate(boolean isDuplicate) {
		this.isDuplicate = isDuplicate;
	}

	public String getCancerType() {
		return cancerType;
	}

	public void setCancerType(String cancerType) {
		this.cancerType = cancerType;
	}

	public String getCancerTypeDetailed() {
		return cancerTypeDetailed;
	}

	public void setCancerTypeDetailed(String cancerTypeDetailed) {
		this.cancerTypeDetailed = cancerTypeDetailed;
	}

	public String getGene() {
		return gene;
	}

	public void setGene(String gene) {
		this.gene = gene;
	}

	public String getCenter() {
		return center;
	}

	public void setCenter(String center) {
		this.center = center;
	}

	public String getBuild() {
		return build;
	}

	public void setBuild(String build) {
		this.build = build;
	}

	public String getChromosome() {
		return chromosome;
	}

	public void setChromosome(String chromosome) {
		this.chromosome = chromosome;
	}

	public String getStart() {
		return start;
	}

	public void setStart(String start) {
		this.start = start;
	}

	public String getEnd() {
		return end;
	}

	public void setEnd(String end) {
		this.end = end;
	}

	public String getStrand() {
		return strand;
	}

	public void setStrand(String strand) {
		this.strand = strand;
	}

	public String getConsequence() {
		return consequence;
	}

	public void setConsequence(String consequence) {
		this.consequence = consequence;
	}

	public String getVariantType() {
		return variantType;
	}

	public void setVariantType(String variantType) {
		this.variantType = variantType;
	}

	public String getRef() {
		return ref;
	}

	public void setRef(String ref) {
		this.ref = ref;
	}

	public String getAlt1() {
		return alt1;
	}

	public void setAlt1(String alt1) {
		this.alt1 = alt1;
	}

	public String getAlt2() {
		return alt2;
	}

	public void setAlt2(String alt2) {
		this.alt2 = alt2;
	}

	public String getRsid() {
		return rsid;
	}

	public void setRsid(String rsid) {
		this.rsid = rsid;
	}

	public String getSample() {
		return sample;
	}

	public void setSample(String sample) {
		this.sample = sample;
	}

	public String getTumourRefCount() {
		return tumourRefCount;
	}

	public void setTumourRefCount(String tumourRefCount) {
		this.tumourRefCount = tumourRefCount;
	}

	public String getTumourAltCount() {
		return tumourAltCount;
	}

	public void setTumourAltCount(String tumourAltCount) {
		this.tumourAltCount = tumourAltCount;
	}

	public String getTumourTotalCount() {
		return tumourTotalCount;
	}

	public void setTumourTotalCount(String tumourTotalDepth) {
		this.tumourTotalCount = tumourTotalDepth;
	}

	public String getHgvsc() {
		return hgvsc;
	}

	public void setHgvsc(String hgvsc) {
		this.hgvsc = hgvsc;
	}

	public String getHgvsp() {
		return hgvsp;
	}

	public void setHgvsp(String hgvsp) {
		this.hgvsp = hgvsp;
	}

	public String getEnsembleTranscriptId() {
		return ensembleTranscriptId;
	}

	public void setEnsembleTranscriptId(String ensemblTranscriptId) {
		this.ensembleTranscriptId = ensemblTranscriptId;
	}

	public String getRefseq() {
		return refseq;
	}

	public void setRefseq(String refseq) {
		this.refseq = refseq;
	}

	public Integer getProtpos() {
		return protpos;
	}

	public void setProtpos(Integer protpos) {
		this.protpos = protpos;
	}

	public String getExon() {
		return exon;
	}

	public void setExon(String exon) {
		this.exon = exon;
	}

	public String getPolyphenPrediction() {
		return polyphenPrediction;
	}

	public void setPolyphenPrediction(String polyphenPrediction) {
		this.polyphenPrediction = polyphenPrediction;
	}

	public String getSiftPrediction() {
		return siftPrediction;
	}

	public void setSiftPrediction(String siftPrediction) {
		this.siftPrediction = siftPrediction;
	}

	public String getPatient() {
		return patient;
	}

	public void setPatient(String patient) {
		this.patient = patient;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public String getOncotreeCode() {
		return oncotreeCode;
	}

	public void setOncotreeCode(String oncotreeCode) {
		this.oncotreeCode = oncotreeCode;
	}

	public String getSampleType() {
		return sampleType;
	}

	public void setSampleType(String sampleType) {
		this.sampleType = sampleType;
	}

	public String getAssayId() {
		return assayId;
	}

	public void setAssayId(String assayId) {
		this.assayId = assayId;
	}


	/**
	 * Considered a duplicate if there is a match on patient and protein change.
	 * @return
	 */
	public String getKeyForDuplicateRemovalMapBasedOnHgvsp() {

		return patient + ":" + hgvsp;
	}
	


	/**
	 * Considered a duplicate if there is a match on patient and genomic change.
	 * @return
	 */
	public String getKeyForDuplicateRemovalMapBasedOnHgvsc() {

		return patient + ":" + hgvsc;
	}

	/**
	 * Returns true if the sample is from the primary site. In v17.0 values are one
	 * of: 'Metastasis', 'Not Applicable or Heme', 'Not Collected', 'Unspecified',
	 * 'Primary'. Values in v17.0 are not null so this is future-proofing.
	 * 
	 * @return
	 */
	public boolean isPrimary() {
		return sampleType != null && sampleType.equalsIgnoreCase("Primary");
	}

	/**
	 * Returns true if there is a meaningful oncotree code. Values in v17.0 are not
	 * null, empty or blank but some have entry 'UNKNOWN'.
	 * Ideally this would be based on a controlled oncotree vocabulary for
	 * the correct version of oncotree, but this is hard to obtain.
	 * 
	 * @return
	 */
	public boolean hasOncotreeCode() {
		return oncotreeCode != null && !oncotreeCode.equalsIgnoreCase("UNKNOWN");
	}
	
	/**
	 * Method based on only indicator of sample date: The age of the patient at the time that the sequencing results were reported.
	 * @param other
	 * @return
	 */
	public boolean isMoreRecentThan(Mutation other) {
		
		int thisAge, otherAge;
		if(age.equals("<18")) {
			thisAge = 17;
		} else if (age.equals(">89")) {
			thisAge = 90;
		} else if (age.equalsIgnoreCase("Unknown")) {
			thisAge = -1;
		} else {
			thisAge = Integer.valueOf(age);
		}
		if(other.getAge().equals("<18")) {
			otherAge = 17;
		} else if (other.getAge().equals(">89")) {
			otherAge = 90;
		} else if (other.getAge().equalsIgnoreCase("Unknown")) {
			otherAge = -1;
		} else {
			otherAge = Integer.valueOf(other.getAge());
		}
		return thisAge > otherAge;
	}
 
	public boolean inframeDeletionMatchesOrIsSmaller(String vuaHgvs) {
		
		//Can't compare if variant does not have HGVS values so return false but return true if its an exact match
		if(vuaHgvs.startsWith("p.")) {
			
			if(this.hgvsp == null) {
				return false;
			} 
			if(this.hgvsp.equals(vuaHgvs)) {
			
				return true;
			}			
		}
		if(vuaHgvs.startsWith("c.")) {
			
			if(this.hgvsc == null) {
				return false;
			} 
			if(this.hgvsc.equals(vuaHgvs)) {
			
				return true;
			}			
		}


		//look for smaller inframe deletions
		int [] rangeOfInframeDeletionUnderAssessment, rangeOfThisInframeDeletion;
		try {
			rangeOfInframeDeletionUnderAssessment = getLowerAndUpperValuesFromHgvsForInframeIndels(vuaHgvs);
			rangeOfThisInframeDeletion = vuaHgvs.startsWith("p.") ? getLowerAndUpperValuesFromHgvsForInframeIndels(this.hgvsp) : getLowerAndUpperValuesFromHgvsForInframeIndels(this.hgvsc);
		}
		catch (NumberFormatException nfe) {
			
			LOGGER.debug("Inframe deletion had hgvsp {} or hgvsc {} without numeric value",hgvsp, hgvsc);
			nfe.printStackTrace();
			return false;			
		}
		//Non-exact matches that are the same size such as delins should not be counted.
		if(rangeOfThisInframeDeletion[0] == rangeOfInframeDeletionUnderAssessment[0] && rangeOfThisInframeDeletion[1] == rangeOfInframeDeletionUnderAssessment[1]) {

			return false;
		}
		//Overlaps because it is an exact match on start and end genomic position or codon or because its smaller and lies within the ROI of the variant under assessment
		if(rangeOfThisInframeDeletion[0] >= rangeOfInframeDeletionUnderAssessment[0] && rangeOfThisInframeDeletion[1] <= rangeOfInframeDeletionUnderAssessment[1]) {

			return true;
		}
		return false;
	}
	
	private int[] getLowerAndUpperValuesFromHgvsForInframeIndels(String hgvs) throws NumberFormatException {
	
		if(hgvs.contains("_")) {
			String [] hgvsSplit = hgvs.split("_");
			String numbersLower = hgvsSplit[0].replaceAll("[^0-9]", "");
			String numbersUpper = hgvsSplit[1].replaceAll("[^0-9]", "");
			return new int [] { Integer.parseInt(numbersLower), Integer.parseInt(numbersUpper) };
		} else {
			String numbers = hgvs.replaceAll("[^0-9]", "");
			return new int [] { Integer.parseInt(numbers), Integer.parseInt(numbers) };
		}
	}

	
	@Override
	public String toString() {
		return "Mutation [gene=" + gene + ", chromosome=" + chromosome + ", start=" + start + ", end=" + end + ", ref="
				+ ref + ", alt2=" + alt2 + ", sample=" + sample + ", hgvsc=" + hgvsc + ", hgvsp=" + hgvsp + ", patient="
				+ patient + "]";
	}

	public String getProtposAsString() {

		return protpos == null ? "" : protpos.toString();
	}
}
