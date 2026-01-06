package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DepositeDAO 
{
	public int deposite(String AccNo, String balance)
	{
		
		
		String quary="update login set BALANCE = BALANCE + ? where AACNO =?";
		int result =0;
		
		try
		{
			Connection con =DBConnection.connect();
			PreparedStatement pstmt=con.prepareStatement(quary);
			
			pstmt.setString(1,balance );
			pstmt.setString(2, AccNo);
			
			
			
			result =pstmt.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return result;
		
		
	}

}
