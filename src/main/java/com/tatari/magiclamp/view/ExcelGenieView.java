package com.tatari.magiclamp.view;


import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.tatari.magiclamp.domain.Mutation;
import com.tatari.magiclamp.report.MutationReport;


public class ExcelGenieView extends AbstractXlsxView {


	@Override
	protected void buildExcelDocument(Map<String, Object> model, Workbook workbook,
			jakarta.servlet.http.HttpServletRequest request, jakarta.servlet.http.HttpServletResponse response)
			throws Exception {
		MutationReport mutationReport = (MutationReport) model.get("mutationReport");

		response.setHeader("Content-Disposition",
				"attachment; filename=\"GENIE-" + mutationReport.getGene() + "-" + mutationReport.getConsequenceCategory() + "-" + mutationReport.getPrimarySearchTerm() + "-" + mutationReport.getTimestampWithNoWhiteSpace() + ".xlsx\"");

		Font boldFont = workbook.createFont();
		boldFont.setBold(true);

		CellStyle boldStyle = workbook.createCellStyle();
		boldStyle.setFont(boldFont);

		CellStyle headerStyle = workbook.createCellStyle();
		headerStyle.setFont(boldFont);
		headerStyle.setAlignment(CellStyle.ALIGN_CENTER);

		Sheet metadataSheet = workbook.createSheet("Report Metadata");
		int rowCount = 0;

		Row row = metadataSheet.createRow(rowCount++);
		Cell cell = row.createCell(0);
		cell.setCellValue("Report Date:");
		cell.setCellStyle(boldStyle);
		cell = row.createCell(1);
		cell.setCellValue(mutationReport.getReportDate());

		row = metadataSheet.createRow(rowCount++);
		cell = row.createCell(0);
		cell.setCellValue("Report Time:");
		cell.setCellStyle(boldStyle);
		cell = row.createCell(1);
		cell.setCellValue(mutationReport.getTime());
		
		row = metadataSheet.createRow(rowCount++);
		cell = row.createCell(0);
		cell.setCellValue("MagicLamp Version:");
		cell.setCellStyle(boldStyle);
		cell = row.createCell(1);
		cell.setCellValue("v1.0");
		
		row = metadataSheet.createRow(rowCount++);
		cell = row.createCell(0);
		cell.setCellValue("Matched Count:");
		cell.setCellStyle(boldStyle);
		cell = row.createCell(1);
		cell.setCellValue(mutationReport.getMatches());
		
		row = metadataSheet.createRow(rowCount++);
		cell = row.createCell(0);
		cell.setCellValue("Unique Patient Count:");
		cell.setCellStyle(boldStyle);
		cell = row.createCell(1);
		cell.setCellValue(mutationReport.getUniquePatients());

		row = metadataSheet.createRow(rowCount++);
		cell = row.createCell(0);
		cell.setCellValue("Total Count Before Removing Duplicates:");
		cell.setCellStyle(boldStyle);
		cell = row.createCell(1);
		cell.setCellValue(mutationReport.getTotalMatches());
		
		row = metadataSheet.createRow(rowCount++);
		cell = row.createCell(0);
		cell.setCellValue("Additional Duplicate Annotation Parameter:");
		cell.setCellStyle(boldStyle);
		cell = row.createCell(1);
		cell.setCellValue(mutationReport.getDuplicationParameter());
		
		row = metadataSheet.createRow(rowCount++);
		cell = row.createCell(0);
		cell.setCellValue("Gene:");
		cell.setCellStyle(boldStyle);
		cell = row.createCell(1);
		cell.setCellValue(mutationReport.getGene());

		row = metadataSheet.createRow(rowCount++);
		cell = row.createCell(0);
		cell.setCellValue("Start Codon:");
		cell.setCellStyle(boldStyle);
		cell = row.createCell(1);
		cell.setCellValue(mutationReport.getStartCodonAsString());
		
		row = metadataSheet.createRow(rowCount++);
		cell = row.createCell(0);
		cell.setCellValue("HGVS:");
		cell.setCellStyle(boldStyle);
		cell = row.createCell(1);
		cell.setCellValue(mutationReport.getHgvsAsString());
		

		row = metadataSheet.createRow(rowCount++);
		cell = row.createCell(0);
		cell.setCellValue("Classifications:");
		cell.setCellStyle(boldStyle);
		cell = row.createCell(1);
		cell.setCellValue("");
				
		List<String> consequences = mutationReport.getConsequences();
		for(String consequence: consequences) {
			row = metadataSheet.createRow(rowCount++);
			cell = row.createCell(0);
			cell.setCellValue("");
			cell.setCellStyle(boldStyle);
			cell = row.createCell(1);
			cell.setCellValue(consequence);
		}
		metadataSheet.autoSizeColumn(0);
		metadataSheet.autoSizeColumn(1);

		appendSheet("Matches", workbook, mutationReport);

	}
	
	public void appendSheet(String name, Workbook workbook, MutationReport mutationReport) {
		

		Font boldFont = workbook.createFont();
		boldFont.setBold(true);
		CellStyle boldStyle = workbook.createCellStyle();
		boldStyle.setFont(boldFont);
		CellStyle headerStyle = workbook.createCellStyle();
		headerStyle.setFont(boldFont);
		headerStyle.setAlignment(CellStyle.ALIGN_CENTER);
		
		Sheet sampleSheet = workbook.createSheet(name);
		int rowCount = 0;
		Row row = sampleSheet.createRow(rowCount++);
		Cell cell = row.createCell(0);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("Hugo_Symbol");
		cell = row.createCell(1);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("Center");
		cell = row.createCell(2);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("NCBI_Build");
		cell = row.createCell(3);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("Chromosome");
		cell = row.createCell(4);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("Start_Position");
		cell = row.createCell(5);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("End_Position");
		cell = row.createCell(6);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("Strand");
		cell = row.createCell(7);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("Consequence");
		cell = row.createCell(8);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("Variant Classification");
		cell = row.createCell(9);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("Variant Type");
		cell = row.createCell(10);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("Tumor_Seq_Allele1");
		cell = row.createCell(11);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("Tumor_Seq_Allele1");
		cell = row.createCell(12);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("Tumor_Seq_Allele2");
		cell = row.createCell(13);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("dbSNP_RS");
		cell = row.createCell(14);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("Tumor_Sample_Barcode");
		cell = row.createCell(15);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("t_ref_count");
		cell = row.createCell(16);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("t_alt_count");
		cell = row.createCell(17);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("HGVSc");
		cell = row.createCell(18);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("HGVSp_short");
		cell = row.createCell(19);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("Transcript_ID");
		cell = row.createCell(20);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("RefSeq");
		cell = row.createCell(21);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("Protein_position");
		cell = row.createCell(22);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("Exon_Number");
		cell = row.createCell(23);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("Polyphen_Prediction");
		cell = row.createCell(24);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("SIFT_Prediction");
		cell = row.createCell(25);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("t_depth");
		cell = row.createCell(26);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("PATIENT_ID");
		cell = row.createCell(27);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("AGE_AT_SEQ_REPORT");
		cell = row.createCell(28);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("ONCOTREE_CODE");
		cell = row.createCell(29);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("SAMPLE_TYPE");
		cell = row.createCell(30);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("SEQ_ASSAY_ID");
		cell = row.createCell(31);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("CANCER_TYPE");
		cell = row.createCell(32);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("CANCER_TYPE_DETAILED");
		cell = row.createCell(33);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("CANCER_TYPE_HIGH_LEVEL");
		cell = row.createCell(34);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("DUPLICATE");
		cell = row.createCell(35);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("COUNTABLE");
		cell = row.createCell(36);
		cell.setCellStyle(headerStyle);
		cell.setCellValue("GENIE_VERSION");
		
		
		List<Mutation> mutations = mutationReport.getMutationsMatched();

	
		for (Mutation mutation : mutations) {
			row = sampleSheet.createRow(rowCount++);
			row.createCell(0).setCellValue(mutation.getGene());
			row.createCell(1).setCellValue(mutation.getCenter());
			row.createCell(2).setCellValue(mutation.getBuild());
			row.createCell(3).setCellValue(mutation.getChromosome());
			row.createCell(4).setCellValue(mutation.getStart());
			row.createCell(5).setCellValue(mutation.getEnd());
			row.createCell(6).setCellValue(mutation.getStrand());
			row.createCell(7).setCellValue(mutation.getConsequence());
			row.createCell(8).setCellValue(mutation.getVariantClassification());
			row.createCell(9).setCellValue(mutation.getVariantType());
			row.createCell(10).setCellValue(mutation.getRef());
			row.createCell(11).setCellValue(mutation.getAlt1());
			row.createCell(12).setCellValue(mutation.getAlt2());
			row.createCell(13).setCellValue(mutation.getRsid());
			row.createCell(14).setCellValue(mutation.getSample());
			row.createCell(15).setCellValue(mutation.getTumourRefCount());
			row.createCell(16).setCellValue(mutation.getTumourAltCount());
			row.createCell(17).setCellValue(mutation.getHgvsc());
			row.createCell(18).setCellValue(mutation.getHgvsp());
			row.createCell(19).setCellValue(mutation.getEnsembleTranscriptId());
			row.createCell(20).setCellValue(mutation.getRefseq());
			row.createCell(21).setCellValue(mutation.getProtposAsString());
			row.createCell(22).setCellValue(mutation.getExon());
			row.createCell(23).setCellValue(mutation.getPolyphenPrediction());
			row.createCell(24).setCellValue(mutation.getSiftPrediction());
			row.createCell(25).setCellValue(mutation.getTumourTotalCount());
			row.createCell(26).setCellValue(mutation.getPatient());
			row.createCell(27).setCellValue(mutation.getAge());
			row.createCell(28).setCellValue(mutation.getOncotreeCode());
			row.createCell(29).setCellValue(mutation.getSampleType());
			row.createCell(30).setCellValue(mutation.getAssayId());
			row.createCell(31).setCellValue(mutation.getCancerType());
			row.createCell(32).setCellValue(mutation.getCancerTypeDetailed());
			row.createCell(33).setCellValue(mutation.getCancerTypeHighLevel());
			row.createCell(34).setCellValue(mutation.isDuplicate());
			row.createCell(35).setCellValue(mutation.isCountable());
			row.createCell(36).setCellValue(mutation.getGenieVersion());

		}
		sampleSheet.autoSizeColumn(0);
		sampleSheet.autoSizeColumn(1);
		sampleSheet.autoSizeColumn(2);
		sampleSheet.autoSizeColumn(3);
		sampleSheet.autoSizeColumn(4);
		sampleSheet.autoSizeColumn(5);
		sampleSheet.autoSizeColumn(6);
		sampleSheet.autoSizeColumn(7);
		sampleSheet.autoSizeColumn(8);
		sampleSheet.autoSizeColumn(9);
		sampleSheet.autoSizeColumn(10);
		sampleSheet.autoSizeColumn(11);
		sampleSheet.autoSizeColumn(12);
		sampleSheet.autoSizeColumn(13);
		sampleSheet.autoSizeColumn(14);
		sampleSheet.autoSizeColumn(15);
		sampleSheet.autoSizeColumn(16);
		sampleSheet.autoSizeColumn(17);
		sampleSheet.autoSizeColumn(18);
		sampleSheet.autoSizeColumn(19);
		sampleSheet.autoSizeColumn(20);
		sampleSheet.autoSizeColumn(21);
		sampleSheet.autoSizeColumn(22);
		sampleSheet.autoSizeColumn(23);
		sampleSheet.autoSizeColumn(24);
		sampleSheet.autoSizeColumn(25);
		sampleSheet.autoSizeColumn(26);
		sampleSheet.autoSizeColumn(27);
		sampleSheet.autoSizeColumn(28);
		sampleSheet.autoSizeColumn(29);
		sampleSheet.autoSizeColumn(30);
		sampleSheet.autoSizeColumn(31);
		sampleSheet.autoSizeColumn(32);
		sampleSheet.autoSizeColumn(33);
		sampleSheet.autoSizeColumn(34);
		sampleSheet.autoSizeColumn(35);
		sampleSheet.autoSizeColumn(36);
		sampleSheet.setAutoFilter(new CellRangeAddress(0, 0, 0, 36));
	}


}
