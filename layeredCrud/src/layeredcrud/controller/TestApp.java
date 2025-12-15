package layeredcrud.controller;

import java.util.Scanner;

import layeredcrud.dto.Student;
import layeredcrud.service.StudentService;
import layeredcrud.servicefactory.StudentServiceFactory;

public class TestApp {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        boolean run= true;
		while (run) {
			System.out.println("1. Add student Detail");
			System.out.println("2. Search Student");
			System.out.println("3. Update Student Detail");
			System.out.println("4. Delete Student Detail");
			System.out.println("5. Exit");

			int choice = sc.nextInt();
			switch (choice) {
			case 1: {
				StudentService studentservice = StudentServiceFactory.getStudentService();
				System.out.println("enter id :- ");
				int id = sc.nextInt();
				System.out.println("enter name :-");
				String name = sc.next();
				System.out.println("enter age :- ");
				int age = sc.nextInt();
				System.out.println("enter address :- ");
				String address = sc.next();
				String msg = studentservice.addStudent(id, name, age, address);
				if (msg.equalsIgnoreCase("success")) {
					System.out.println("record inserted successfully");
				} else {
					System.out.println("record inserted failed");
				}
				break;

			}

			case 2: {
				StudentService studentservice = StudentServiceFactory.getStudentService();
				System.out.println("Enter the id:-");
				int id =sc.nextInt();
				Student student = studentservice.searchStudent(id);
				System.out.println("_____________________________________________________________________________________");
				System.out.println(student.getSid()+" "+student.getSname()+" "+student.getSage()+" "+student.getSaddress());
				System.out.println("_____________________________________________________________________________________");
                  break;
			}

			case 3: {
				StudentService studentservice = StudentServiceFactory.getStudentService();
				System.out.println("enter new id :- ");
				int id = sc.nextInt();
				System.out.println("enter new name :-");
				String name = sc.next();
				System.out.println("enter new age :- ");
				int age = sc.nextInt();
				System.out.println("enter new address :- ");
				String address = sc.next();

				String msg = studentservice.updateStudent(id, name, age, address);
				if (msg.equalsIgnoreCase("success")) {
					System.out.println("record inserted successfully");
				} else {
					System.out.println("record inserted failed");
				}
				break;

			}

			case 4: {
				StudentService studentservice = StudentServiceFactory.getStudentService();
				System.out.println("Enter the id ");
				int id = sc.nextInt();
				String msg = studentservice.deleteStudent(id);
				if (msg.equalsIgnoreCase("success")) {
					System.out.println("record deletion successfully");
				} else {
					System.out.println("record deletion failed");
				}
				break;

			}
			
			case 5:{
				run=false;
				System.out.println("Closing the Application ");
				break;
			}
			default:{
				System.out.println("invalid choice!!!!! Check the Menu Dhyanse");
			}

			}
		}

	}

}
