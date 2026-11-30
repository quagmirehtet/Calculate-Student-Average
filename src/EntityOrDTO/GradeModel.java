package EntityOrDTO;

import java.util.*;

public class GradeModel {

	private List<Double> grades = new ArrayList<>();

	private int studentId;

	private String studentName;

	public GradeModel(int studentId, String studentName) {

		setStudentId(studentId);
		setStudentName(studentName);

	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {

		if (studentId <= 0) {

			throw new IllegalArgumentException("Student ID must be positive number.");

		}

		this.studentId = studentId;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		
		if(studentName==null || studentName.isBlank()) {
			
			throw new IllegalArgumentException("Student name cannot be empty.");
			
		}
		
		this.studentName = studentName.trim();
	}

	public void addGrade(double grade) {
		if (grade < 0 || grade > 100) {
			throw new IllegalArgumentException("Grade must be between 0 and 100.");
		}

		grades.add(grade);
	}

	public List<Double> getGrades() {
		return Collections.unmodifiableList(grades);
	}

	public int getCount() {
		return grades.size();

	}
	
	@Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Grades: %s", studentId, studentName, grades);
    }

}
