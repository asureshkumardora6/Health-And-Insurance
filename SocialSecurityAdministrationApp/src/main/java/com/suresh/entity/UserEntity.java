package com.suresh.entity;

import java.util.Date;

import com.suresh.util.SSNId;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="UserEnroll")
public class UserEntity {
	
	@Id
	@Column(name = "SSN_ID")
	@SSNId
	private String enrollId;
	
	@Column(name = "FIRST_NAME")
	private String firstName;
	
	@Column(name = "LAST_NAME")
	private String lastName;
	
	@Column(name = "GENDER")
	private String gender;
	
	@Column(name = "DATE_OF_BIRTH")
	private Date dob;
	
	@Column(name = "STATE_NAME")
	private String stateName;
	
	//@Column(name = "PHOTO")
	//private Blob photo;
	

}
