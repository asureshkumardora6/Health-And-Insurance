package com.tcs.ies.dc.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "DC_PLANS")
public class DCPlanEntity {

	@Id
	@GeneratedValue
	@Column(name="ID")
	private Integer planId;
	@Column(name="CASE_ID")
	private Integer caseId;
	@Column(name = "FIRST_NAME")
	private String firstName;
	@Column(name = "LAST_NAME")
	private String lastName;
	@Column(name = "DC_PLANS")
	private String plns;
	
}
