package com.pack1;

import java.io.Serializable;
//select * from login;
//select * from transactions;
public class LoginBean implements Serializable
{
	private String AccNo,HolderName,balance;
	
	
	public LoginBean ()
	{
		
	}


	public String getAccNo() {
		return AccNo;
	}


	public void setAccNo(String accNo) {
		AccNo = accNo;
	}


	public String getHolderName() {
		return HolderName;
	}


	public void setHolderName(String holderName) {
		HolderName = holderName;
	}


	public String getBalance() {
		return balance;
	}


	public void setBalance(String balance) {
		this.balance = balance;
	}
	
	
}


	