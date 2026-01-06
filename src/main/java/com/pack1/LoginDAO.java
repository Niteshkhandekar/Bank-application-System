package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginDAO
{
	public LoginBean getLogin(String AccNo,String HolderName)
	{
		LoginBean lb=null;
		
		try
		{
			Connection con =DBConnection.connect();
			PreparedStatement pstmt=con.prepareStatement("select * from login where AACNO =? and HolderName=? ");
			
			pstmt.setString(1, AccNo);
			pstmt.setString(2, HolderName);
			
			ResultSet rs =pstmt.executeQuery();
			
			if(rs.next())
			{
				lb=new LoginBean();
				lb.setAccNo(rs.getString(1));
				lb.setHolderName(rs.getString(2));
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return lb;
	}

}
