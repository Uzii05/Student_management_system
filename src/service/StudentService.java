package service;

import java.util.ArrayList;
import java.util.Scanner;
import model.Student;

public class StudentService {
	
	ArrayList<Student> list = new ArrayList<>();
	
	Scanner sc=new Scanner(System.in);
	
	//create 
	public void addStudent() {
		System.out.println("Enter ID: ");
		int id = sc.nextInt();
		sc.nextLine();
		
		System.out.print("Enter Name: ");
		String name = sc.nextLine();
		
		System.out.print("Age: ");
		int a = sc.nextInt();
		
		Student st = new Student(id, name, a);
		list.add(st);
		System.out.println("Student added Successfully");
	}
	
	public void viewStudents() {
		if(list.isEmpty()) {
			System.out.println("No Student Found");
			return;
		}
		for (Student s:list) {
			s.display();
		}
		
	}
	
	public void updateStudent() {
		System.out.println("Enter the student ID: ");
		int id=sc.nextInt();
		boolean found=false;
		for(Student s:list) {
			if(s.getId()==id) {
				sc.nextLine();
				
				System.out.print("Enter the new name: ");
				String name=sc.nextLine();
				
				System.out.print("Enter New Age: ");
				int age=sc.nextInt();
				
				s.setName(name);
				s.setAge(age);
				
				System.out.println("Student update Successfully");
				
				found= true;
			}
		}
		if(!found) {
			System.out.println("Student Not Found");
		}
	}
	
	public void deleteStudent() {
		System.out.print("Enter Student ID to delete: ");
		int id=sc.nextInt();
		boolean found=false;
		for(Student s:list) {
			if(s.getId()==id) {
				list.remove(s);
		
				System.out.println("Student Delete Successfully");
				found=true;
				break;
			}
		}
		if(!found) {
			System.out.println("Student Not found");
		}
		
	}

}
