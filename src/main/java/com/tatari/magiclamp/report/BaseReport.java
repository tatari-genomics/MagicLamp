package com.tatari.magiclamp.report;



import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;



public class BaseReport implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
		
	private LocalDateTime reportTimestamp;

	public BaseReport() {
		super();
		reportTimestamp = LocalDateTime.now();
	}
	
	public String getTime() {
		
		return reportTimestamp.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
	}
	
	public String getTimestampWithNoWhiteSpace() {
		
		return reportTimestamp.format(DateTimeFormatter.ofPattern("ddMMMyyyy'T'HHmmss"));
	}
	
	public String getReportDate() {
		
		return reportTimestamp.format(DateTimeFormatter.ofPattern("dd MMM yyyy"));
	}	
}

