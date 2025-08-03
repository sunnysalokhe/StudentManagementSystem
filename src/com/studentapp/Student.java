package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

	private String name;
	private int age;
	private String studentId;
	private List<String> courses;
	
	//student class is Immutable
	public Student(String name, int age, String studentId) {
		super();
		if(validateAge(age) && validateName(name) && validateStudentId(studentId)) {
		this.name = name;
		this.age = age;
		this.studentId = studentId;
		courses = new ArrayList<String>();
		}
		
	}
	
	public boolean validateStudentId(String studentId) {
		String studentIDRegex = "S-[0-9]+$"; //S-100
		Pattern studentIdpattern = Pattern.compile(studentIDRegex);
		Matcher studentIdMatcher = studentIdpattern.matcher(studentId);
		if(studentIdMatcher.matches()) {
			return true;
		}
		else {
			System.err.println("Invalid student id, Use the correct format eg- S-001 ");
			return false;
		}
		
	}

	public void enrollCourse(String course ) {
		if(validateCourseName(course)) {
		if(!courses.contains(course)) {
			courses.add(course);
			System.out.println("Student is enrolled to "+ course + " course Successfully !! ");
				
		}
		else {
			System.err.println("Student is already enrolled to course " + course);
		}
		}
	}
	
	public void printStudentInfo() {
		System.out.println("============ Student Information ==========");
		System.out.println("Student Name : " +name);
		System.out.println("Student Age : " +age);
		System.out.println("Student ID : " +studentId);
		System.out.println("Enrolled for : " +courses);
		
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}
	
	public boolean validateAge(int age) {
		if(age >= 19 && age<= 35) {
			return true;
		}
		else {
			System.err.println("Invalid age, Age should be between 19 to 35");
			return false;
		}
	}
	
	public boolean validateName(String name) {
		
		String nameRegex = "^[a-zA-Z\\s]+$";
		Pattern namepattern = Pattern.compile(nameRegex);
		Matcher nameMatcher = namepattern.matcher(name);
		if(nameMatcher.matches()) {
			return true;
		}
		else {
			System.err.println("Invlaid name !! Please enter alphabets only");
			return false;
		}
	}
	
	public boolean validateCourseName(String course) {
		if(course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("SDET") || course.equalsIgnoreCase("DevOps") || course.equalsIgnoreCase("DSA")) {
			return true;
		}
		else {
			System.err.println("Invalid course name !! Please select course from the list [Java, SDET, DevOPs, DSA] ");
			return false;
		}
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentId() {
		return studentId;
	}

	public List<String> getCourses() {
		return courses;
	}

	
}