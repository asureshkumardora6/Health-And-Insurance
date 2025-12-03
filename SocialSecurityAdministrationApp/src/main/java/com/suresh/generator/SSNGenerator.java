package com.suresh.generator;




import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;

public class SSNGenerator implements IdentifierGenerator {


	private static final long serialVersionUID = 1L;
	private static final String PREFIX="532";
	private static final String MID="12";
	String lastValue=null;

	
	
	@Override
	public Object generate(SharedSessionContractImplementor session, Object object) throws NullPointerException{
		
		JdbcConnectionAccess jdbcConnectionAccess = session.getJdbcConnectionAccess();
		try {
			Connection con = jdbcConnectionAccess.obtainConnection();
			Statement statement = con.createStatement();
			String sql="SELECT SSN_ID.nextval from dual";
			ResultSet rs = statement.executeQuery(sql);
			if (rs.next()) {
				Integer intValue = Integer.valueOf(rs.getInt(1));
				lastValue=String.format("%04d",intValue) ;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return PREFIX+"-"+MID+"-"+lastValue;
	}



}
