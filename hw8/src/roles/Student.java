package roles;
import courses.Course;
import java.util.*;

/**
 * A class representing a student.
 * @author Razan Kaddoura and Luke Kramer
 */
public class Student extends User {

	/**
	 * ArrayList to hold all instances of students
	 */
	private static ArrayList<User> students = new ArrayList<>();

	/**
	 * Hashmap to hold student courses and grades
	 */
	private Map<Course, String> coursesGrades;

	/**
	 * Constructor to create a student.
	 *
	 * @param ID            of the student
	 * @param name          of the student
	 * @param username      of the student
	 * @param password      of the student
	 * @param coursesGrades hashmap of student grades for each course
	 */
	public Student(int ID, String name, String username, String password, Map<Course, String> coursesGrades) {
		super(name, ID, username, password);

		if (coursesGrades != null) {
			this.coursesGrades = coursesGrades;
		} else {
			this.coursesGrades = new HashMap<>();
		}


	}

	/**
	 * Method to get ArrayList of all Student objects
	 *
	 * @return ArrayList of student objects
	 */
	public static ArrayList<User> getStudents() {
		return students;
	}

	/**
	 * Method to add a student to the list of students
	 *
	 * @param student to add
	 */
	public static void addStudent(Student student) {
		students.add(student);
	}

	/**
	 * Method to get a students grades for courses they have completed
	 *
	 * @return HashMap of courses completed with given grades
	 */
	public Map<Course, String> getCourseGrades() {
		return coursesGrades;
	}


	/**
	 * Method to display the menu of options for a student user
	 */
	@Override
	public void displayMenu() {
		System.out.println("-------------------------------");
		System.out.println("Welcome, " + this.getName());
		System.out.println("-------------------------------");

		System.out.println("1 -- View all courses\n" +
				"2 -- Add courses to your list\n" +
				"3 -- View enrolled courses\n" +
				"4 -- Drop courses in your list\n" +
				"5 -- View grades\n" +
				"6 -- Return to previous menu\n\n" +
				"Please enter your option, eg. '1'.");
	}

	/**
	 * Method to return a Student object using a given ID number
	 *
	 * @param ID to find student
	 * @return Student object with given ID
	 */
	public static Student getStudentWithID(int ID) {

		// parse the list of students to find a student with the given ID number
		for (User studentUser : students) {
			Student student = (Student) studentUser;
			if (student.getID() == ID) {
				// return the student if found
				return student;
			}
		}

		// return null if no such student found
		return null;
	}

	/**
	 * Method to return a Student object using a given username
	 *
	 * @param username to find student
	 * @return Student object with given ID
	 */
	public static Student getStudentWithUsername(String username) {

		// parse the list of students to find a student with the given ID number
		for (User studentUser : students) {
			Student student = (Student) studentUser;
			if (student.getUsername().equals(username)) {
				// return the student if found
				return student;
			}
		}

		// return null if no such student found
		return null;
	}


	/**
	 * Method to add course to student's schedule.
	 * Check that the course does not have a time conflict with classes student is already enrolled in.
	 *
	 * @param courseID to add to the schedule
	 * @return true if course was added, false otherwise
	 */
	public boolean addCourse(String courseID) {

		// find the desired course in course list
		Course courseWanted = Course.findCourse(courseID);

		// notify the user if the course doesn't exist
		if (courseWanted == null) {
			System.out.println("This course does not exist.");
			return false;
		}

		// check if the student has already taken the course
		for (Course course : coursesGrades.keySet()) {
			if (courseWanted.getCourseID().equals(course.getCourseID())) {
				System.out.println("You have already completed this course");
				return false;
			}
		}

		// check if the student is already enrolled in the course
		if (courseWanted.getStudents().contains(this)) {
			// notify student that they're already enrolled in the course
			System.out.println("This course is already in your list.");
			return false;
		}

		// if they are not enrolled, check for a conflict with their existing courses
		// parse through all the student's courses and compare against course they want to add
		for (Course course : Course.getCourses()) {
			if (course.getStudents().contains(this) && course.hasConflict(courseWanted)) {
				System.out.println("This course conflicts with another in your list.");
				return false;
			}
		}

		// add course if no conflict was found
		courseWanted.addStudent(this);
		System.out.println("Course added successfully.");
		return true;


	}

	/**
	 * Method to remove a student from the given course
	 *
	 * @param courseID of course to remove the student from
	 * @return true if student was successfully removes, false otherwise
	 */
	public boolean dropCourse(String courseID) {

		// find the desired course in course list
		Course courseWanted = Course.findCourse(courseID);

		// notify the user if the course doesn't exist
		if (courseWanted == null) {
			System.out.println("This course does not exist.");
			return false;
		}

		// if the student is enrolled in the course, remove them
		if (courseWanted.getStudents().contains(this)) {
			courseWanted.removeStudent(this);
			System.out.println("Course successfully removed");
			return true;
		} else {
			// notify and return false if student was not enrolled in the course
			System.out.println("You are not enrolled in this course.");
			return false;
		}

	}

	/**
	 * Method to print the courses the student is enrolled in.
	 */
	public void viewEnrolledCourses() {

		boolean exists = false;

		// loop over and print the courses that have the student enrolled
		for (Course course : Course.getCourses()) {
			if (course.getStudents().contains(this)) {
				System.out.println(course);
				exists = true;
			}
		}

		// notify the student if they are not enrolled in any courses
		if (!exists) {
			System.out.println("You are not enrolled in any courses");
		}
	}

	/**
	 * Method to view student's grades by printing them.
	 */
	public void viewGrades() {
		if (coursesGrades.isEmpty()) {
			System.out.println("You have not completed any courses.");
		} else {
			System.out.println("Here are the courses you have taken, with your grade in letter format:");
			for (Map.Entry<Course, String> courseGrade : coursesGrades.entrySet()) {
				Course course = courseGrade.getKey();
				String grade = courseGrade.getValue();
				System.out.println("Grade of " + course.getCourseID() + " " + course.getCourseName() + ": " + grade);
			}
		}

	}
}
