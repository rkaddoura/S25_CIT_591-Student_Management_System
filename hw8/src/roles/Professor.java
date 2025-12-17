package roles;
import courses.Course;
import java.util.ArrayList;


/**
 * Class that represents a professor in the Student Management System.
 *
 * @author Razan Kaddoura and Luke Kramer
 */
public class Professor extends User{

	/**
	 * ArrayList to hold all instances of professors
	 */
	private static ArrayList<User> professors = new ArrayList<>();

	/**
	 * Constructor to create a Professor.
	 *
	 * @param name of the professor
	 * @param ID of the professor
	 * @param username of the professor
	 * @param password of the professor
	 */
	public Professor(String name, int ID, String username, String password) {
		super(name, ID, username, password);
	}


	/**
	 * Method to get ArrayList of all Professor objects
	 *
	 * @return ArrayList of professor objects
	 */
	public static ArrayList<User> getProfessors(){
		return professors;
	}

	/**
	 * Method to add a professor to the list of professors
	 */
	public static void addProf(Professor prof) {
		professors.add(prof);
	}

	/**
	 * Method to return a Professor object using a given ID number
	 *
	 * @param ID to find professor
	 * @return Professor object with given ID
	 */
	public static Professor getProfessorWithID(int ID) {
		for (User professorUser : professors) {
			Professor professor = (Professor) professorUser;
			if (professor.getID() == ID) {
				return professor;
			}
		}
		return null;
	}

	/**
	 * Method to return a Professor object using a given username
	 *
	 * @param username to find professor
	 * @return Professor object with given ID
	 */
	public static Professor getProfessorWithUsername(String username) {
		for (User professorUser : professors) {
			Professor professor = (Professor) professorUser;
			if (professor.getUsername().equals(username)) {
				return professor;
			}
		}
		return null;
	}

	/**
	 * Method to return the courses the professor is set to lecture in.
	 *
	 * @return ArrayList with professor's courses
	 */
	public ArrayList<Course> getProfessorCourses() {

		ArrayList<Course> courses = new ArrayList<> ();
		for (Course course: Course.getCourses()){
			if (course.getLecturer().equals(this.getName())){
				courses.add(course);
			}
		}
		return courses;
	}

	/**
	 * Method to display options to the professor's options
	 */
	public void displayMenu() {
		System.out.println("-------------------------------");
		System.out.println("Welcome," + this.getName());
		System.out.println("-------------------------------");

		System.out.println("1 -- View given courses\n" +
				"2 -- View student list of the given course\n" +
				"3 -- Return to previous menu\n\n" +
				"Please enter your option, eg. '1'.");

	}

	/**
	 * Method to view the courses the professor is assigned to.
	 * Prints the course information to the user.
	 */
	public void viewGivenCourses() {
		System.out.println("------- The Course List -------");

		ArrayList<Course> courses = this.getProfessorCourses();
		if (courses.isEmpty()){
			System.out.println("You do not have any courses.");
		}else{
			for (Course course: courses){
				System.out.println(course);
			}
		}
	}

	/**
	 * Method to view the list of students in the given course.
	 * Prints the student information to the user.
	 *
	 * @param courseID to retrieve student list for
	 */
	public void viewStudents(String courseID){

		// find the course of interest
		Course courseWanted = Course.findCourse(courseID);

		if (courseWanted == null){
			// notify the user if the course does not exist
			System.out.println("This course does not exist.");
		}else if (courseWanted.getLecturer().equals(this.getName())){
			// if the course exists and the user is the lecturer
			System.out.println("Students in your course " + courseWanted.getCourseName() + ":");

			if (courseWanted.getStudents().isEmpty()) {
				// notify the user if there are no students enrolled in the course
				System.out.println("There are no students enrolled in this course.");
			}else{
				//print student ID and name
				for (Student student : courseWanted.getStudents()){
					System.out.println(student.getID() + " "+ student.getName());
				}
			}
		}else{
			// notify the user if they are not a lecturer of this course
			System.out.println("This is not one of your courses.");
		}

	}



}
