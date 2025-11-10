package com.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import com.dao.StudentDAO;
import com.dao.StudentDAOImp;
import com.model.Student;


@WebServlet("/StudentUpdateForm")
public class StudentUpdateForm extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public StudentUpdateForm() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		int id = Integer.parseInt(request.getParameter("id"));
		
		StudentDAO dao= new StudentDAOImp();
		
		Student student = dao.findStudentById(id);
		
		out.print("<form action = 'studentUpdateServlet' method='get' >");
		out.print("<input type='text' name = 'id' value='" + student.getId() + "'>");
		out.print("<input type='text' name='name' value='" + student.getName() + "'>");
		out.print("<input type='text' name='marks' value='"+ student.getMarks()+ "'>");
		
		out.print("<input type='submit' value='UPDATE' > ");
		out.print("</form>");
	
	}

}
