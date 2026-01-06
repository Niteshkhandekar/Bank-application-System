package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/DepositServlet")
public class DepositeServlet  extends HttpServlet
{
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException
    {
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		DepositeDAO dao = new DepositeDAO();
		
		String accountnumber=req.getParameter("acc");
		String Depositeamount=req.getParameter("name1");
		double deposite =0.0;
		try
		{
			 deposite=Double.parseDouble(Depositeamount);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		int result=dao.deposite(accountnumber, Depositeamount);
		
		if(result <=0)
		{
			pw.println("Amount is not deposite");
			
			RequestDispatcher rd = req.getRequestDispatcher("deposite.html");
			rd.include(req, res);
		}
		else
		{
               pw.println("Amount is  deposite");
               
               ServletContext sc=req.getServletContext();
               sc.setAttribute(Depositeamount, Depositeamount);
               
               req.setAttribute("msg1", "Amount is deposite");
			
			RequestDispatcher rd = req.getRequestDispatcher("deposite.jsp");
			rd.include(req, res);
		}
		
		
		
		
		
    }

}
