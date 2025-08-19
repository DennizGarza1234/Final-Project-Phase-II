package gpa;

public class Course {
		
	public static void main(String[] args) {
	}
	
		 private String name;
		 private int creditHours;
		 private String letterGrade;
		
		public Course(String name, int creditHours, String letterGrade) {
			this.name = name;
			this.creditHours = creditHours;
			this.letterGrade = letterGrade;
		}
		
		public String getName() { return name; }
		public int getCreditHours() { return creditHours; }
		public String getLetterGrade() { return letterGrade; }
		
		public double getGradePoints() {
			return GPACalculator.convertLetterToPoints(letterGrade);
		}
}