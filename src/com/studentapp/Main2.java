package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main2 {
	
	public static List<Student> studentList;

	public static void main(String[] args) {
		
		System.out.println("*********** Student Management System ***********");
		
		studentList = new ArrayList<Student>();
		
		Student s1 = new Student("Sunny", 20, "S-1");
		s1.enrollCourse("Java");
		s1.enrollCourse("DSA");
		s1.enrollCourse("SDET");
		s1.enrollCourse("DevOps");
		s1.printStudentInfo();
		
		
		Student s2 = new Student("Virat", 35, "S-005");
		s2.enrollCourse("SDET");
		
		
		Student s3 = new Student("Rohit",34, "S-10");
		s3.enrollCourse("DevOps");
		
		Student s4 = new Student("Bumrah", 20, "s-15");
		s4.enrollCourse("Java");
		
		Student s5 = new Student("Jaddu", 27, "S-345");
		s5.enrollCourse("DSA");
		
		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);
		studentList.add(s4);
		studentList.add(s5);
		
		Student result = findStudentById("S-15");
		System.out.println("Result is : " + result);
		
		sortByName();
		
	}
	
	//comparator is an interface used to define custom sorting logic. You implement the compare() method which compares 2 objects 
	//and returns integer value based on there order. 
	private static void sortByName() {
		
		Comparator<Student> studentNameComparator = (s1, s2) -> s1.getName().compareTo(s2.getName());
		Collections.sort(studentList, studentNameComparator);
		System.out.println(studentList);
		
//		Comparator<Student> studentNameComparator = (o1,o2) -> o1.getName().compareTo(o2.getName());
//		
//		Collections.sort(studentList,studentNameComparator);
//		System.out.println(studentList);
		
	}

	public static Student findStudentById(String studentId) {
		
		Student result = null;
		try {
		result = studentList.stream().filter(x ->x.getStudentId().equalsIgnoreCase(studentId))
		.findFirst()
		.orElseThrow(()-> new RuntimeException("No Data Found"));
		}
		catch(RuntimeException e) {
			System.err.println("Student with ID "+studentId+" not found");
		}
		return result;
	}

}
