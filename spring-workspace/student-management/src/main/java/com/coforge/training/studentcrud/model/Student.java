package com.coforge.training.studentcrud.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
* Author	:Virendra.1.Kumar
* Date		:Aug 1, 2025
* Time		:12:59:05 PM
* Project	:student-management
*/

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Student {

	private int rollNo;
    private String firstName;
    private String lastName;
    private String gender;
    private String course;
    
//	public Student() {
//		super();
//	}
//
//	public Student(int rollNo, String firstName, String lastName, String gender, String course) {
//		super();
//		this.rollNo = rollNo;
//		this.firstName = firstName;
//		this.lastName = lastName;
//		this.gender = gender;
//		this.course = course;
//	}
    
    
}
