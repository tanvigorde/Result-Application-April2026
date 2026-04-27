package main;

import java.util.Scanner;

import entity.Student;
import helper.OutputHelper;
import Repository.StudentRepository;

public class Test {

	public static void main(String[] args) {
		//scanner
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter name of student : ");
		String name = sc.next();
		
		//Required objects
		StudentRepository repository = new StudentRepository();
		OutputHelper helper = new OutputHelper();

		//switch case
		switch (name) {
		case "Ram": {
			//get student object
			Student ram = repository.getRamObject();
			// print student object
			helper.printStudentDetails(ram);
			break;
		}
		case "Sham": {
			Student sham = repository.getShamObject();
			helper.printStudentDetails(sham);
			break;
		}
		default:
			System.err.println("Please enter a proper name ");
		}

	}

}