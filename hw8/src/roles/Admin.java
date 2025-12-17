package roles;
import courses.Course;
import java.util.ArrayList;
import java.util.Map;


/**
 * Class that represents an administrator in the Student Management System.
 * @author Razan Kaddoura and Luke Kramer
 */
public class Admin extends User{

	/**
	 * ArrayList to hold all instances of admins
	 */
	private static ArrayList<User> admins = new ArrayList<>();

	/**
	 * Constructor to create an administrator.
	 *
	 * @param name of the administrator
	 * @param ID of the administrator
	 * @param username of the administrator
	 * @param password of the administrator
	 */
	public Admin(int ID, String name, String username, String password) {
		super(name, ID, username, password);
	}


	/**
	 * Method to display the menu of options for a Admin user
	 */
	@Override
	public void displayMenu() {
		System.out.println("-------------------------------");
		System.out.println("Welcome," + this.getName());
		System.out.println("-------------------------------");

		System.out.println("1 -- View all courses\n" +
				"2 -- Add new course\n" +
				"3 -- Delete courses\n" +
				"4 -- Add new professor\n" +
				"5 -- Delete professor\n" +
				"6 -- Add new student\n" +
				"7 -- Delete student\n"+
				"8 -- Return to previous menu\n\n"+
				"Please enter your option, eg. '1'.");
	}


	/**
	 * Method to get ArrayList of all Admin objects
	 *
	 * @return ArrayList of admin objects
	 */
	public static ArrayList<User> getAdmins(){
		return admins;
	}

	public static void addAdmin(Admin admin) {
		admins.add(admin);
	}

	/**
	 * Method to view all the students in the system
	 */
	public void viewStudents(){
		for (User student: Student.getStudents()){
			System.out.println(student);
		}
	}

	/**
	 * Method to view all the professors in the system
	 */
	public void viewProfessors(){
		for (User professor: Professor.getProfessors()){
			System.out.println(professor);
		}
	}

	/**
	 * Method to add a new course to the system.
	 *
	 * @param courseID of the course
	 * @param courseName name of the course
	 * @param lecturerID ID of the lecturer
	 * @param days that the course is held
	 * @param startTime of the course on the assigned day(s)
	 * @param endTime of the course on the assigned day(s)
	 * @param capacity maximum capacity of the course
	 * @return true if course was successfully added, false otherwise
	 */
	public boolean addCourse(String courseID, String  courseName, int lecturerID, String days, String startTime, String endTime, int capacity) {

		// find the lecturer of the course using the provided ID
		Professor lecturer = Professor.getProfessorWithID(lecturerID);

		// create a new course
		Course newCourse = new Course(courseID, courseName, lecturer.getName(), days, startTime, endTime, capacity);

		// check if professor has conflicts in their schedule
		for (Course course : lecturer.getProfessorCourses()) {
			if (newCourse.hasConflict(course)) {
				// if a conflict exist, do not add the course and notify the user
				System.out.println("The new added course has time conflict with course: " + course);
				System.out.println("Unable to add new course: " + newCourse);
				return false;
			}
		}

		// if not conflict, ass the course and notify the user
		Course.getCourses().add(newCourse);
		System.out.println("Successfully added the new course: " + newCourse);
		return true;

	}

	/**
	 * Method to remove a course from the system.
	 *
	 * @param courseID ID of course to delete
	 */
	public void deleteCourse(String courseID){

		// find the course using the course ID
		Course courseWanted = Course.findCourse(courseID);

		// if the course does not exist, notify the user and exit the function
		if (courseWanted == null){
			System.out.println("This course does not exist.");
			return;
		}

		// if course was found, remove it and notify the user
		Course.getCourses().remove(courseWanted);
		System.out.println("Course successfully removed.");

	}

	/**
	 * Method to add a student to the system.
	 *
	 * @param studentID ID of the student to add
	 * @param studentName name of the student to add
	 * @param username username of the student ot add
	 * @param password password of the student to add
	 * @param studentCourses HashMap of courses containing student's previously taken classes and associated grades
	 */
	public void addStudent(int studentID, String studentName, String username, String password, Map<Course, String> studentCourses) {
		// create a student with the given information
		Student student = new Student(studentID, studentName, username, password, studentCourses);
		// add the student and notify the user
		Student.getStudents().add(student);
		System.out.println("Successfully added the new student: " + studentID + studentName);
	}

	/**
	 * Method to remove a student from the system.
	 *
	 * @param studentID ID of the student to remove
	 */
	public void deleteStudent(int studentID){

		// find the student using the given ID
		Student studentWanted = Student.getStudentWithID(studentID);

		// if no student was located, notify the user and return
		if (studentWanted == null){
			System.out.println("This student does not exist.");
			return;
		}

		// if a student was found, remove them and notify the user
		Student.getStudents().remove(studentWanted);
		System.out.println("Student successfully removed.");

	}

	/**
	 * Method to add a professor to the system.
	 *
	 * @param profID ID of the professor to add
	 * @param name name od the professor to add
	 * @param username username of the professor to add
	 * @param password password of the professor to add
	 */
	public void addProfessor(int profID, String name, String username, String password){
		// create a professor with given information
		Professor prof = new Professor(name, profID, username, password);

		// add the professor and notify the user
		Professor.getProfessors().add(prof);
		System.out.println("Successfully added the new professor: " + profID + name);

	}

	/**
	 * Method to remove a professor from the system.
	 *
	 * @param profID ID of the student to remove
	 */
	public void deleteProfessor(int profID){

		// find the professor using the given ID
		Professor profWanted = Professor.getProfessorWithID(profID);

		// if no professor was located, notify the user and return
		if (profWanted == null){
			System.out.println("This professor does not exist.");
			return;
		}

		// if a professor was found, remove them and notify the user
		Professor.getProfessors().remove(profWanted);
		System.out.println("Professor successfully removed.");

	}



}
