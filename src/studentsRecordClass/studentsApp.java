package studentsRecordClass;

	import java.util.Scanner;

	//A program to show that Java supports OOP concepts such as classes, objects, attributes and methods

	//studentRecord class
	class StudentRecord {
	    //student details
	    String studentID;
	    String name;
	    String course;

	    //Constructor to initialize student details when an object is created
	    public StudentRecord(String studentID, String name, String course) {
	        this.studentID = studentID;
	        this.name = name;
	        this.course = course;
	    }

	    //displayInfo Method
	    public void displayInfo() {
	        System.out.println("Student ID: " + studentID);
	        System.out.println("Name: " + name);
	        System.out.println("Course: " + course);
	    }
	}

	//StudentApp class 
	public class studentsApp {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        //Prompting the user for input
	        System.out.print("Enter Student ID: ");
	        String inputID = scanner.nextLine();

	        System.out.print("Enter Name: ");
	        String inputName = scanner.nextLine();

	        System.out.print("Enter Course: ");
	        String inputCourse = scanner.nextLine();

	        //Instantiate a StudentRecord object using the input from the user
	        StudentRecord student = new StudentRecord(inputID, inputName, inputCourse);

	        //displayInfo method to display details
	        System.out.println("\n--- Student Details ---");
	        student.displayInfo();

	        scanner.close();
	    }
	}

