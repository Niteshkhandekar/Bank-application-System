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
@WebServlet("/login")
public class LoginSevlet extends HttpServlet
{
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException
    {
		LoginDAO dao = new LoginDAO();
		PrintWriter pw =res.getWriter();
		res.setContentType("text/html");
		
		String AccountNumber=req.getParameter("ac");
	  String HolderName =req.getParameter("hn");
	  
	  LoginBean lb = dao.getLogin(AccountNumber, HolderName);
	  
	  if(lb==null)
	  {
		  pw.println("Login Not  succesfull");
		  RequestDispatcher rd =req.getRequestDispatcher("index.html");
		  rd.include(req, res);
	  }
	  else
	  {
		  ServletContext sc = req.getServletContext();
		  sc.setAttribute(AccountNumber, AccountNumber);
		  
		  req.setAttribute("msg", "Login Succfully");
//		  pw.println("Login succesfull");
		  RequestDispatcher rd =req.getRequestDispatcher("login.jsp");
		  rd.include(req, res);
	  }
		
    }

}
