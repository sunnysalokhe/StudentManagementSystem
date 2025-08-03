package com.studentapp;

public class Main {

	public static void main(String[] args) {
		
		System.out.println("*********** Student Management System ***********");
		
		Student s1 = new Student("Sunny", 20, "S-1");
		s1.enrollCourse("Java");
		s1.enrollCourse("DSA");
		s1.enrollCourse("SDET");
		s1.enrollCourse("DevOps");
		s1.printStudentInfo();
		//System.out.println(s1);
		//s1.enrollCourse("Python");
		//s1.enrollCourse("Java");
		//s1.printStudentInfo();
		
		Student s2 = new Student("Virat", 35, "S-005");
		s2.enrollCourse("SDET");
		s2.printStudentInfo();
		//System.out.println(s2);
		
		Student s3 = new Student("Rohit",34, "S-10");
		s3.enrollCourse("DevOps");
		s3.printStudentInfo();
		//System.out.println(s3);
	}

}
