package com.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.EmployeeDAO;
import com.model.Employee;


@WebServlet("/edituser")
public class DeleteEmployee extends HttpServlet 
{
	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		Employee employee = new Employee();
	
		String email= request.getParameter("email");
		
		
		EmployeeDAO dao = new EmployeeDAO();
		try
		{
			boolean status =dao.deleteEmployee(email);
			if(status)
			{
			   dao.commit();	
			   response.sendRedirect("findAll");
			}
			
		}
		catch(SQLException e)
		{
			e.getMessage();
			
		}
		

	}

}