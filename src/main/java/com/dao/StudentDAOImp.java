package com.dao;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.model.Student;
import com.util.DBUtility;

public class StudentDAOImp implements StudentDAO{
	
	
	public int saveStudent(Student student) {
		int noOfRows = 0;
		String sql = "INSERT INTO STUDENTS VALUES (?,?,?)";
		try(Connection con = DBUtility.getInstance().getDBConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			
			ps.setString(1, student.getName());
			ps.setInt(2, student.getMarks());
			ps.setInt(3, student.getId());
			
			noOfRows = ps.executeUpdate();
			
		}catch (Exception e) {
			System.err.print("Add Studnet" + e.getMessage());
		}
		return noOfRows;
	}
	
	public List<Student> getAllStudents(){
		List<Student> studentList = new ArrayList<Student>();
		String sql = "SELECT * FROM STUDENTS";
		try(Connection con = DBUtility.getInstance().getDBConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			ResultSet rs  = ps.executeQuery();
			
			while(rs.next()) {
				Student student = new Student(rs.getInt(1), rs.getString(2), rs.getInt(3));
				studentList.add(student);
			}
		} catch(Exception e) {
			System.err.println("READ ALL Students" + e.getMessage());
		}
		return studentList;
		
	}
	
	public int updateStudent(Student student) {
		int noOfRows = 0;
		String sql = "UPDATE STUDENTS SET name =? , marks=? where id=?";
		try(Connection con = DBUtility.getInstance().getDBConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			
			ps.setInt(1, student.getId());
			ps.setString(2, student.getName());
			ps.setInt(3, student.getMarks());
			
			noOfRows = ps.executeUpdate();
		} catch (Exception e) {
			System.err.println("UPDATE Students" + e.getMessage());
		}
		return noOfRows;
	}
	
	
	public Student findStudentById(int id) {
		Student student = null;
		String sql = "SELECT * FROM STUDENTS WHERE id=?";
		
		try(Connection con = DBUtility.getInstance().getDBConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				student = new Student(rs.getInt(1), rs.getString(2), rs.getInt(3));
			}
			
		} catch (Exception e) {
			System.out.print("Read Student by Id" + e.getMessage());
		}
		return student;
	}
	
	public int deleteStudent(int id) {
		int noOfRows = 0;
		String sql = "DELETE FROM STUDENTS WHERE id=?";
		
		try(Connection con = DBUtility.getInstance().getDBConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			
			ps.setInt(1, id);
			
			noOfRows = ps.executeUpdate();
		} catch(Exception e) {
			System.out.println("DELETE STUDENTS" + e.getMessage());
		}
		return noOfRows;
	}
	

}

















