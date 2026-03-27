package projects;

//sub class -1
class UndergraduateStudent implements Student {

	String name;
	String rollno;
	int marks;
	String grade;

	@Override
	public void registerStudent(String name, String rollno, int marks) {
		this.name = name;
		this.rollno = rollno;
		this.marks = marks;

	}

	@Override
	public void calculateGrade() {

		if (marks >= 90) {
			grade = "A";
		}

		else if (marks >= 80) {
			grade = "B";
		}

		else if (marks >= 70) {
			grade = "C";
		}

		else if (marks >= 50) {
			grade = "D";
		}

		else {
			grade = "Fail";
		}

	}

	@Override
	public void showStudentInfo() {
		System.err.println("Undergraduate student registered successfully.");
		System.out.println("Your Name :- " + name);
		System.out.println("Roll_No   :- " + rollno);
		System.out.println("Marks     :- " + marks);
		System.out.println("Grade     :- " + grade);

	}

}

//sub class-2
class PostgraduateStudent implements Student {
	String name;
	String rollno;
	int marks;
	String grade;

	@Override
	public void registerStudent(String name, String rollno, int marks) {
		this.name = name;
		this.rollno = rollno;
		this.marks = marks;
	}

	@Override
	public void calculateGrade() {

		if (marks >= 90)
			grade = "A+";
		else if (marks >= 75)
			grade = "A";
		else if (marks >= 60)
			grade = "B";
		else
			grade = "Fail";

	}

	@Override
	public void showStudentInfo() {

		System.err.println("Postgraduate student registered successfully.");
		System.out.println("Your Name :- " + name);
		System.out.println("Roll_No   :- " + rollno);
		System.out.println("Marks     :- " + marks);
		System.out.println("Grade     :- " + grade);

	}

}

public class Student_Management_System {

	void main() {
		System.out.println("===== STUDENT MANAGEMENT SYSTEM (Interface Version) =====");
		System.out.println();
	
		UndergraduateStudent U = new UndergraduateStudent();
		U.registerStudent("Keerthi", "21q91a67g8", 90);
		U.calculateGrade();
		U.showStudentInfo();
		
		System.out.println("************************************************************");
		
		PostgraduateStudent P=new PostgraduateStudent();
		P.registerStudent("Keerthi", "21q91a67g8", 56);
		P.calculateGrade();
		P.showStudentInfo();
		

	}

}
