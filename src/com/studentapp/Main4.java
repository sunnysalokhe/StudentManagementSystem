package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main4 {
	
	public static List<Student> studentList;
	private static Scanner scanner;

	public static void main(String[] args) {
		
		System.out.println("*********** Student Management System ***********");
		
		studentList = new ArrayList<Student>();
		
		scanner = new Scanner(System.in);
		
		while(true) {
			System.out.println("**************WELCOME*************");
			
		System.out.println("Select an option - ");
		System.out.println("1. Register a Student");
		System.out.println("2. Find Student with StudentId");
		System.out.println("3. List all student information");
		System.out.println("4. List student order in Sorted order");
		System.out.println("5. Exit");
		int option = scanner.nextInt();
		
		switch (option) {
		case 1:
			enrolStudent(scanner);
			break;
			
		case 2:
			findStudentById(scanner);
			break;
			
		case 3:
			printAllStudentData();
			break;
			
		case 4:
			sortByName();
			break;
			
		case 5:
			exit();
			break;

		default:
			System.out.println("Invlid Option Selected !! Select option between 1 to 4" );
			break;
		}
		}
		
	}
	
	private static void exit() {
		System.out.println("Exit Application");
		System.exit(0);
		
	}

	private static void printAllStudentData() {
		if(studentList.size()>0) {
		System.out.println("-------------- Student Information --------------");
		for (Student student : studentList) {
			student.printStudentInfo();
			
			System.out.println("**********************************");
		}
		
		}else {
			System.err.println(" Student list is empty !! No student data found");
		}
	}

	public static void findStudentById(Scanner scanner2) {
		Student studentFound = null;
		
		System.out.println("Enter Student ID : ");
		String studentId = scanner2.next();
		
		try {
		studentFound = studentList.stream().filter(student ->student.getStudentId().equalsIgnoreCase(studentId))
		.findFirst()
		.orElseThrow(()-> new RuntimeException("No Data Found"));
		}
		catch(RuntimeException e) {
			System.err.println("Student with ID "+studentId+" not found");
		}
		studentFound.printStudentInfo();
	}

	private static void enrolStudent(Scanner scanner2) {
		System.out.println("Enter student name : ");
		String studentName = scanner2.next();
		
		System.out.println("Enter Student Age : ");
		int studentAge = scanner2.nextInt();
		
		System.out.println("Enter Student ID : ");
		String studentId = scanner2.next();
		
		Student newStudent = new Student(studentName, studentAge, studentId);
		studentList.add(newStudent);
		//System.out.println("Student added Successfully");
		
		while(true) {
			System.out.println("Enter the course to be enrolled... type done to exit");
			String studentCourse = scanner2.next();
			if(studentCourse.equals("done")) {
				break;
			}
		
			 newStudent.enrollCourse(studentCourse);
		}
		
		newStudent.printStudentInfo();
		
		//System.out.println("Enrolled to the course !!");
	}

	//comparator is an interface used to define custom sorting logic. You implement the compare() method which compares 2 objects 
	//and returns integer value based on there order. 
	private static void sortByName() {
		
		Comparator<Student> studentNameComparator = (s1, s2) -> s1.getName().compareTo(s2.getName());
		Collections.sort(studentList, studentNameComparator);
		//System.out.println(studentList);
		printAllStudentData();
		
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
