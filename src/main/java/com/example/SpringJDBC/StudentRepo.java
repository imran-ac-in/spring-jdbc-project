package com.example.SpringJDBC;
import java.util.List;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository

public class StudentRepo {
	
	private JdbcTemplate jdbc;
	

	public JdbcTemplate getJdbc() {
		return jdbc;
	}
	
	
    @Autowired
	public void setJdbc(JdbcTemplate jdbc) {
		this.jdbc = jdbc;
	}
	
	

	@Override
	public String toString() {
		return "StudentRepo [findAll()=" + findAll() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ ", toString()=" + super.toString() + "]";
	}

	public void save(student s) {
		// TODO Auto-generated method stub
		System.out.println("added");
		
	}

	public List<student> findAll() {
		 
		 List<student> students = new ArrayList<>();
		 return students;
	}

}
