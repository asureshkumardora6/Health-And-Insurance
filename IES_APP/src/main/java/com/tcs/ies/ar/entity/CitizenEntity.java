package com.tcs.ies.ar.entity;

import java.util.Date;

import com.tcs.ies.ar.util.AppRegID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "CITIZEN_DETAILS")
public class CitizenEntity {

	@Id
	@Column(name = "CITIZEN_ID")
	//@AppRegID
	@GeneratedValue
	private Integer citizenId;
	@Column(name = "FIRST_NAME")
	private String firstName;
	@Column(name = "LAST_NAME")
	private String lastName;
	@Column(name = "EMAIL")
	private String email;
	@Column(name = "DATE_OF_BIRTH")
	private Date dob;
	@Column(name = "GENDER")
	private String gender;
	@Column(name = "SSN")
	private String ssn;
	@Column(name = "PHONE_NUMBER")
	private Long phoneNumber;
	
}
