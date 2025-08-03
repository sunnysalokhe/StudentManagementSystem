package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main3 {
	
	public static List<Student> studentList;

	public static void main(String[] args) {
		
		System.out.println("*********** Student Management System ***********");
		
		studentList = new ArrayList<Student>();
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter student name...");
		String name = scanner.next();
		System.out.println("You have entered the name: " +name);
		
		System.out.println("Enter student age...");
		int age = scanner.nextInt();
		System.out.println("Student age is : " +age);
		
		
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
