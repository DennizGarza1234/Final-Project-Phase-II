package gpa;

public class ExampleUsage {

	public static void main(String[] args) {
		
		 Student student = new Student("Alice");

	        student.addCourse(new Course("Math", 3, "A"));
	        student.addCourse(new Course("History", 4, "B+"));
	        student.addCourse(new Course("Science", 2, "C"));

	        double gpa = GPACalculator.calculateGPA(student);
	        System.out.println(student.getName() + "'s GPA: " + gpa);
	    }
	}