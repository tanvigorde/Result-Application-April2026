package helper;

import entity.Student;

public class OutputHelper {
	
	public void printStudentDetails(Student s) {
		
		System.out.println("id : " + s.id );
		System.out.println("name : " +s.firstName);
		System.out.println("Last name : " + s.lastName);
		System.out.println("English Marks : " +s.englishObtained);
		System.out.println("Maths marks : " + s.mathsObtained);
		System.out.println("Science marks : " + s.scienceObtained);
	}

}


