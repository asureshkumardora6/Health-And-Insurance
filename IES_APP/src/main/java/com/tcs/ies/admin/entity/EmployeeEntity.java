package com.tcs.ies.admin.entity;

import java.time.LocalDate;
import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;
@Data
@Entity
@Table(name = "EMPLOYEE_ACCOUNT")
public class EmployeeEntity {

	@Id
	@GeneratedValue
	@Column(name = "EMPLOYEE_ID")
	private Integer empId;
	@Column(name = "FIRST_NAME")
	private String firstName;
	@Column(name = "LAST_NAME")
	private String lastName;
	@Column(name = "EMAIL")
	private String email;
	@Column(name = "PASSWORD")
	private String password;
	
	 @Column(name = "DATE_OF_BIRTH")
	 @DateTimeFormat(pattern = "yyyy-MM-dd")
	 private LocalDate dob;
	 
	@Column(name = "GENDER")
	private String gender;
	@Column(name = "SSN")
	private String ssn;
	@Column(name = "PHONE_NUMBER")
	private Long phoneNumber;
	@Column(name = "ROLE")
	private String role;
	@Column(name = "ACCOUNT_STATUS")
	private String status;
	
	
}
