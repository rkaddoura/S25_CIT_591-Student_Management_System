import files.FileInfoReader;
import roles.Admin;
import roles.Professor;
import roles.Student;
import roles.User;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.io.IOException;
import courses.Course;

/**
 * A class to run and manage the roles in the Student Management System
 *
 * @author Razan Kaddoura and Luke Kramer
 */
public class Controller {

	/**
	 * Method to display the main menu options
	 */
	public static void displayMainMenu() {
		System.out.println("-----------------------------");
		System.out.println(" Student Management System ");
		System.out.println("-----------------------------");

		System.out.println("1 -- Login as student\n" +
				"2 -- Login as professor\n" +
				"3 -- Login as admin\n" +
				"4 -- Quit the system\n\n" +
				"Please enter your option, eg. '1'.");
	}

	/**
	 * A method to manage the options offered in the main menu log in the correct user
	 */
	public static void mainMenu() {

		while (true) {
			// display menu and get user input
			displayMainMenu();
			int input = userInputInt("");

			// get username and password input from user
			// attempt login and run program with correct class
			if (input == 1){
				// student class
				while (true) {
					String username = userInputString("Please enter your username, or type 'q' to quit. ");
					if (username.equalsIgnoreCase("q")) {
						break;
					}

					String password = userInputString("Please enter your password, or type 'q' to quit. ");
					if (password.equalsIgnoreCase("q")) {
						break;
					}
					Student student = studentLogin(username, password);
					if (student != null){
						runStudent(student);
						break;
					}
				}

			}else if (input == 2){
				// professor class
				while (true) {

					String username = userInputString("Please enter your username, or type 'q' to quit. ");
					if (username.equalsIgnoreCase("q")) {
						break;
					}

					String password = userInputString("Please enter your password, or type 'q' to quit. ");
					if (password.equalsIgnoreCase("q")) {
						break;
					}
					Professor professor = professorLogin(username, password);
					if (professor != null){
						runProfessor(professor);
						break;
					}
				}

			} else if (input == 3){
				// admin class
				while (true) {

					String username = userInputString("Please enter your username, or type 'q' to quit. ");
					if (username.equalsIgnoreCase("q")) {
						break;
					}

					String password = userInputString("Please enter your password, or type 'q' to quit. ");
					if (password.equalsIgnoreCase("q")) {
						break;
					}

					Admin admin = adminLogin(username, password);
					if (admin != null){
						runAdmin(admin);
						break;
					}
				}
				// option to quit the system
			} else if (input == 4) {
				return;
			}
		}

	}

	/**
	 * Method to collect user input as a String
	 *
	 * @param prompt a question to present to the user
	 * @return String containing user input
	 */
	public static String userInputString(String prompt) {

		Scanner scanner = new Scanner(System.in);
		System.out.println(prompt);
		String input = scanner.nextLine();
		return input;
	}

	/**
	 * Method to collect user input as an integer
	 *
	 * @param prompt a question to present to the user
	 * @return an integer containing user input
	 */
	public static int userInputInt(String prompt) {

		Scanner scanner = new Scanner(System.in);
		System.out.println(prompt);
		int input = scanner.nextInt();
		return input;
	}

	/**
	 * Method to verify the given username and password are a match to a user
	 *
	 * @param username the user entered
	 * @param password the user entered
	 * @param users ArrayList containing either students, professors, or admin
	 * @return a User with the given username and password or null if no user found
	 */
	private static User login(String username, String password, ArrayList<User> users) {
		User userMatch = null;

		// locate user with username
		for (User user: users) {
			if(user.getUsername().equals(username)) {
				userMatch = user;
				break;
			}
		}

		// if a user was found, check that password is correct
		if (userMatch != null) {
			if (userMatch.getPassword().equals(password)) {
				// return user if username and password are correct
				return userMatch;
			} else {
				// notify the user if the password is incorrect
				System.out.println("Incorrect password!");
				return null;
			}
		} else {
			// if no user found, notify user
			System.out.println("This user was not found");
			return null;
		}
	}

	/**
	 * Method to log into an account as a student
	 *
	 * @param username the user entered
	 * @param password the user entered
	 * @return a Student with the given username and password or null if no such student found
	 */
	private static Student studentLogin(String username, String password) {

		// attempt login
		User user = login(username, password, Student.getStudents());

		// if login is successful, cast the user to Student object
		if (user != null) {
			return (Student) user;
		} else {
			return null;
		}
	}

	/**
	 * Method to log into an account as a professor
	 *
	 * @param username the user entered
	 * @param password the user entered
	 * @return a Professor with the given username and password or null if no such professor found
	 */
	private static Professor professorLogin(String username, String password) {

		// attempt login
		User user = login(username, password, Professor.getProfessors());

		// if login is successful, cast the user to Professor object
		if ( user != null) {
			return (Professor) user;
		} else {
			return null;
		}
	}

	/**
	 * Method to log into an account as an admin
	 *
	 * @param username the user entered
	 * @param password the user entered
	 * @return an Admin with the given username and password or null if no such admin found
	 */
	private static Admin adminLogin(String username, String password) {

		//attempt login
		User user = login(username, password, Admin.getAdmins());

		// if login is successful, cast the user to Admin object
		if ( user != null) {
			return (Admin) user;
		} else {
			return null;
		}
	}

	/**
	 * Method to control the system when a user is logged in as a Student
	 *
	 * @param student Student object that is logged in
	 */
	public static void runStudent(Student student){

		// loop until user returns to previous menu
		while (true) {
			// get student's menu choice
			// check if they selected to quit after each input
			student.displayMenu();
			int input = userInputInt("");
			if (input == 1) {
				// option to view all available courses
				student.viewAllCourses();
			} else if (input == 2) {
				// options to add a course
				String courseID = userInputString("Please select the course ID you want to add to your list, eg. " +
						"'CIT590'.\nEnter 'q' to return to the previous menu. ");
				if (courseID.equalsIgnoreCase("q")) {
					break;
				} else {
					student.addCourse(courseID);
				}
			} else if (input == 3) {
				// option to view their courses
				student.viewEnrolledCourses();
			} else if (input == 4) {
				// option to drop a course
				String courseID = userInputString("Please enter the ID of the course which you want to drop, eg. " +
						"'CIT591'.\nEnter 'q' to return to the previous menu. ");
				if (courseID.equalsIgnoreCase("q")) {
					break;
				} else {
					student.dropCourse(courseID);
				}
			} else if (input == 5) {
				// option to view grades for courses they've taken
				student.viewGrades();
			} else if (input == 6) {
				// option to return to main menu
				return;
			}
		}
	}

	/**
	 * Method to control the system when a user is logged in as a Professor
	 *
	 * @param professor Professor object that is logged in
	 */
	public static void runProfessor(Professor professor){

		// loop until user returns to previous menu
		while (true) {
			// get professor's menu choice
			professor.displayMenu();
			int input = userInputInt("");
			if (input == 1) {
				// option to view all courses they are assigned to
				professor.viewGivenCourses();
			} else if (input == 2) {
				// option to view the students in a course they are assigned
				professor.viewGivenCourses();
				String courseID = userInputString("Please enter the course ID, eg. " +
						"'CIS519'.\n Enter 'q' to return to the previous menu. ");
				// check if they selected to quit
				if (courseID.equalsIgnoreCase("q")) {
					break;
				}else{
					professor.viewStudents(courseID);
				}
			} else if (input == 3) {
				// option to return to the main menu
				return;
			}
		}
	}

	/**
	 * Method to control the system when a user is logged in as an Admin
	 *
	 * @param admin Admin object that is logged in
	 */
	public static void runAdmin(Admin admin){

		// loop until user returns to previous menu
		while (true) {
			// get an admin's menu choice
			// check if they selected to quit after each input
			admin.displayMenu();
			int input = userInputInt("");
			if (input == 1) {
				// option to view all the courses in the system
				admin.viewAllCourses();
			} else if (input == 2) {
				//option to add a new course
				//call method to get user input for course information
				adminCreateCourse(admin);
			} else if (input == 3) {
				//option to delete a course
				String courseID = userInputString("Enter the course ID to delete, or type 'q' to end. ");
				if (courseID.equalsIgnoreCase("q")){
					break;
				}else{
					admin.deleteCourse(courseID);
				}
			} else if (input == 4) {
				//option to add a new professor
				//call method to get user input for professor information
				adminCreateProfessor(admin);
			} else if (input == 5) {
				// option to remove a professor
				String profID = userInputString("Enter the professor ID to delete, or type 'q' to end. ");
				// input as string incase they choose to quit
				if (profID.equalsIgnoreCase("q")){
					break;
				}else{
					admin.deleteProfessor(Integer.parseInt(profID));
				}
			} else if (input == 6) {
				//option to add a new student
				//call method to get user input for student information
				adminCreateStudent(admin);
			} else if (input == 7) {
				// option to remove a student
				String studentID = userInputString("Enter the student ID to delete, or type 'q' to end. ");
				if (studentID.equalsIgnoreCase("q")){
					break;
				}else{
					admin.deleteStudent(Integer.parseInt(studentID));
				}
			} else if (input == 8) {
				// option to return to main menu
				return;
			}
		}
	}

	/**
	 * Method to collect user input and creating a course when logged in as an admin
	 *
	 * @param admin object used for operations
	 */
	public static void adminCreateCourse(Admin admin) {

		// instantiate variables to hold input
		String courseID;
		String courseName;
		String startTime;
		String endTime;
		String courseDate;
		int capacity;
		String profID;

		while (true) {
			// loop until user quits or course is created
			while (true) {
				// loop until valid input for courseID is entered
				courseID = userInputString("Enter the course ID, or type 'q' to end. ");
				if (courseID.equalsIgnoreCase("q")) {
					break;
				} else if (Course.findCourse(courseID) != null) {
					System.out.println("That course already exists, please try again or type 'q' to end. ");
				} else {
					break;
				}
			}
			if (courseID.equalsIgnoreCase("q")) {
				break;
			}

			//get course name
			courseName = userInputString("Enter the course name, or type 'q' to end. ");
			if (courseName.equalsIgnoreCase("q")) {
				break;
			}

			// get start time
			startTime = userInputString("Please enter the course start time, or type 'q' to end. eg. '20:00'");
			if (startTime.equalsIgnoreCase("q")) {
				break;
			}

			// get end time
			endTime = userInputString("Please enter the course end time, or type 'q' to end. eg. '20:00'");
			if (endTime.equalsIgnoreCase("q")) {
				break;
			}

			// get dates course is held
			courseDate = userInputString("Please enter the course date, or type 'q' to end. eg. 'MW'");
			if (courseDate.equalsIgnoreCase("q")) {
				break;
			}

			// get course capacity
			String courseCapacity = userInputString("Please enter the user capacity, or type 'q' to end. eg. '72");
			if (courseCapacity.equalsIgnoreCase("q")) {
				break;
			} else {
				// cast to integer if user did not choose to quit
				capacity = Integer.parseInt(courseCapacity);
			}

			while (true) {
				// get lecturer information
				profID = userInputString("Please enter the course lecturer's ID, or type 'q' to quit");
				if (profID.equalsIgnoreCase("q")) {
					break;
				} else if (Professor.getProfessorWithID(Integer.parseInt(profID)) != null){
					// if professor exists, use them to add a course
					break;
				}else{
					// if professor doesn't exist, notify user
					System.out.println("The professor isn't in the system. Please add this professor first.");
					// call to method to collect information to create a new professor
					profID = adminCreateProfessor(admin);
					break;
				}
			}

			if (profID.equalsIgnoreCase("q")) {
				break;
			}

			// add the course
			boolean courseAdded = admin.addCourse(courseID, courseName, Integer.parseInt(profID), courseDate, startTime, endTime, capacity);

			// break if addition was successful
			if (courseAdded){
				break;
			}
		}
	}

	/**
	 * Method to collect user input and creating a professor when logged in as an admin
	 *
	 * @param admin object used for operations
	 */
	public static String adminCreateProfessor(Admin admin){

		// instantiate variables to hold input
		String profID;
		String profName;
		String username;
		String password;


		while (true) {
			// ask for professor's ID until a valid input is received
			profID = userInputString("Please enter the professor's ID, or type 'q' to quit");
			if (profID.equalsIgnoreCase("q")) {
				return "q";
			}else if (Professor.getProfessorWithID(Integer.parseInt(profID)) != null){
				// check if ID is already being used
				System.out.println("The ID already exists");
			}else{
				break;
			}
		}

		// get professor's name
		profName = userInputString("Please enter the professor's name, or type 'q' to quit");
		if (profName.equalsIgnoreCase("q")) {
			return "q";
		}

		// get a valid/unused username
		while (true) {
			username = userInputString("Please enter a username");
			if (Professor.getProfessorWithUsername(username) != null){
				System.out.println("The username you entered is not available.");
			}else{
				break;
			}
		}

		// get a password
		password = userInputString("Please enter a password");

		// add the professor to the system
		admin.addProfessor(Integer.parseInt(profID), profName, username, password);

		return profID;

	}

	/**
	 * Method to collect user input and creating a student when logged in as an admin
	 *
	 * @param admin object used for operations
	 */
	public static void adminCreateStudent(Admin admin){

		// instantiate variables to hold input
		String studentID;
		String studentName;
		String username;
		String password;
		Map<Course, String> studentCourses = new HashMap<>();


		// ask for a student ID until a valid option is entered
		while (true) {
			studentID = userInputString("Please enter the student's ID, or type 'q' to quit");
			if (studentID.equalsIgnoreCase("q")) {
				return;
			}else if (Student.getStudentWithID(Integer.parseInt(studentID)) != null){
				System.out.println("The ID already exists.");
			}else{
				break;
			}
		}

		// get student name
		studentName = userInputString("Please enter the student's name, or type 'q' to quit");
		if (studentName.equalsIgnoreCase("q")) {
			return;
		}

		// ask for a username until a valid one is entered
		while (true) {
			username = userInputString("Please enter a username");
			if (Student.getStudentWithUsername(username) != null){
				System.out.println("The username you entered is not available.");
			}else{
				break;
			}
		}

		// get password
		password = userInputString("Please enter a password:");

		// get course ID and grade for completed courses
		while (true){
			String courseID = userInputString("Please enter ID of a course which this student already took, one at a time\n" +
					"Type 'q' to quit, type 'n' to stop adding");

			if (courseID.equalsIgnoreCase("q")){
				return;
			}else if (courseID.equalsIgnoreCase("n")) {
				// break if they have finished adding courses
				break;
			}else{
				// find the course
				Course course = Course.findCourse(courseID);
				if (course != null){
					// ask for grade and add to course grades list if the course exists
					String grade = userInputString("Please enter a grade, eg, 'A'");
					studentCourses.put(course, grade);
				}
				System.out.println("This course does not exist.");
			}
		}

		// add the student with the given information
		admin.addStudent(Integer.parseInt(studentID), studentName, username, password, studentCourses);

	}

	/**
	 * Main method loads information from files into the system, runs the system, and prints message on exit.
	 */
	public static void main(String[] args) {

		FileInfoReader fileReader = new FileInfoReader();

		// LOAD COURSES
		// try to load data from courseInfo into ArrayList<ArrayList<String>>
		ArrayList<ArrayList<String>> courseData = null;
		try {
			courseData = fileReader.readFile("courseInfo.txt");
		} catch (IOException e) {
			System.out.println("courseInfo.txt could not be found.");
			e.printStackTrace();
		}

		// for each line in courseData create a new course using the values as arguments and add course to list of courses
		for (ArrayList<String> line : courseData) {
			Course newCourse = new Course(line.get(0), line.get(1), line.get(2), line.get(3), line.get(4), line.get(5), Integer.valueOf(line.get(6)));
			Course.addCourse(newCourse);
		}

		// LOAD STUDENTS
		// try to load data from studentInfo into ArrayList<ArrayList<String>>
		ArrayList<ArrayList<String>> studentData = null;
		try {
			studentData = fileReader.readFile("studentInfo.txt");
		} catch (IOException e) {
			System.out.println("studentInfo.txt could not be found.");
			e.printStackTrace();
		}

		// iterate through each line
		for (ArrayList<String> line : studentData) {

			// split the 5th value by , to get individual grade pairs
			String[] grades = line.get(4).split(",");

			// create HashMap to store grade pairs
			Map<Course, String> studentGrades = new HashMap<> ();
			// iterate through each grade pair
			for (String grade : grades) {
				// split by :
				String[] gradePair = grade.split(":");
				for (int i = 0; i < gradePair.length; i++) {
					// clean up any trailing / leading whitespace
					gradePair[i] = gradePair[i].strip();
				}
				// add grades to students map if the course matches
				for (Course course : Course.getCourses()) {
					if (course.getCourseID().equals(gradePair[0])) {
						studentGrades.put(course, gradePair[1]);
					}
				}
			}
			// create new student and add to students list
			Student student = new Student(Integer.parseInt(line.get(0)), line.get(1), line.get(2), line.get(3), studentGrades);
			Student.addStudent(student);
		}

		// LOAD ADMINS
		// try to load data from adminInfo as ArrayList<ArrayList<String>>
		ArrayList<ArrayList<String>> adminData = null;
		try {
			adminData = fileReader.readFile("adminInfo.txt");
		} catch (IOException e) {
			System.out.println("adminInfo.txt could not be found.");
			e.printStackTrace();
		}

		// iterate through each line
		for (ArrayList<String> line : adminData) {
			// create new admin and add admin to admins list
			Admin admin = new Admin(Integer.parseInt(line.get(0)), line.get(1), line.get(2), line.get(3));
			Admin.addAdmin(admin);
		}

		// LOAD PROFESSORS

		// try to load profInfo as ArrayList<ArrayList<String>>
		ArrayList<ArrayList<String>> profData = null;
		try {
			profData = fileReader.readFile("profInfo.txt");
		} catch (IOException e) {
			System.out.println("profInfo.txt could not be found.");
			e.printStackTrace();
		}
		// iterate through each line
		for (ArrayList<String> line : profData) {
			// create new professor using values from line and add to professors list
			Professor prof = new Professor(line.get(0), Integer.parseInt(line.get(1)), line.get(2), line.get(3));
			Professor.addProf(prof);
		}

		mainMenu();
		System.out.println("Goodbye!");

	}
}