package com.tcs.ies.co.entity;

import java.sql.Blob;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "CO_PDFS")
public class CoPDFEntity {
	
	@Id
	@GeneratedValue
	@Column(name="CO_PDF_ID")
	private Integer coPdfId; 
	@Column(name="PLAN_STATUS")
	private String planStatus;
	@Column(name="CASE_NUMBER")
	private String caseNum;
	@Column(name="PDF_DOCUMENT")
	private Blob pdfDoc;
	@Column(name="PLAN_NAME")
	private String planName;             
	
}
