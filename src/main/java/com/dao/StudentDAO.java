package com.dao;

import com.model.Student;
import java.util.List;

public interface StudentDAO {
	
	int saveStudent(Student student);

	List<Student> getAllStudents();
	
	int updateStudent(Student student);
	
	Student findStudentById(int id);
	
	int deleteStudent(int id);
	

}
