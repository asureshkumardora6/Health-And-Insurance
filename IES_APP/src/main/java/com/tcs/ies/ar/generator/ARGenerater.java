package com.tcs.ies.ar.generator;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;



public class ARGenerater implements IdentifierGenerator {
	
	
	  private static final long serialVersionUID = 1L; 
	  private static final String
	  prefix="AR"; 
	  private String suffix="";

	@Override
	public Object generate(SharedSessionContractImplementor session, Object object) {
		System.out.println("************ARGenerater***********");
		  
		  JdbcConnectionAccess jdbcConnectionAccess =session.getJdbcConnectionAccess();
		  
		  try {
			  Connection con = jdbcConnectionAccess.obtainConnection(); 
			  Statement statement = con.createStatement(); 
			  String sql="SELECT AppReg_ID.nextval from dual";
			  ResultSet rs =statement.executeQuery(sql);
			  if (rs.next()) { 
				  Integer intValue =rs.getInt(1); 
				  suffix=String.format("%04d",intValue) ; } }
		  catch (Exception e) {
			  e.printStackTrace();
		  }
		  
		  return prefix+suffix; 
	}


  }
 
