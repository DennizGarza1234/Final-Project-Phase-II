package gpa;

import java.util.HashMap;

public class GPACalculator {
	
	private static final HashMap<String, Double> gradeScale = new HashMap<>();
	    static {
	        gradeScale.put("A", 4.0);
	        gradeScale.put("A-", 3.7);
	        gradeScale.put("B+", 3.3);
	        gradeScale.put("B", 3.0);
	        gradeScale.put("B-", 2.7);
	        gradeScale.put("C+", 2.3);
	        gradeScale.put("C", 2.0);
	        gradeScale.put("C-", 1.7);
	        gradeScale.put("D", 1.0);
	        gradeScale.put("F", 0.0);
	    }

	    public static double calculateGPA(Student student) {
	        double totalPoints = 0;
	        int totalCredits = 0;

	        for (Course course : student.getCourses()) {
	            totalPoints += course.getGradePoints() * course.getCreditHours();
	            totalCredits += course.getCreditHours();
	        }

	        if (totalCredits == 0) return 0.0; // Avoid division by zero
	        return totalPoints / totalCredits;
	    }

	    public static double convertLetterToPoints(String letterGrade) {
	        return gradeScale.getOrDefault(letterGrade.toUpperCase(), 0.0);
	    }
	}