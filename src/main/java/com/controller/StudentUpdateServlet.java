package com.controller;

import jakarta.servlet.RequestDispatcher;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import com.dao.StudentDAOImp;
import com.dao.StudentDAO;
import com.model.Student;


@WebServlet("/StudentUpdateServlet")
public class StudentUpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public StudentUpdateServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		int id = Integer.parseInt(request.getParameter("id"));
		String name = request.getParameter("name");
		int marks = Integer.parseInt(request.getParameter("marks"));
		
		Student student = new Student(id, name, marks);
		
		StudentDAO dao = new StudentDAOImp();
		int count = dao.updateStudent(student);
		
		if(count >0) {
			out.print("<h1> SUCCESS </h1>");
			RequestDispatcher rd = request.getRequestDispatcher("/StudentReadServlet");
			rd.include(request, response);
		} else 
			out.print("<h1> FAIL </h1>");
		
	
	}

}
