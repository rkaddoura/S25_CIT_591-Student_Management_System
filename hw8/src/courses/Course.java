package courses;
import roles.*;
import java.time.LocalTime;
import java.util.ArrayList;

/**
 * Class representing a single course.
 * @author Razan Kaddoura and Luke Kramer
 */
public class Course {

	/**
	 * The course ID
	 */
	private String courseID;

	/**
	 * The name of the course
	 */
	private String courseName;

	/**
	 * The lecturer of the course
	 */
	private String lecturer;

	/**
	 * The start time of the course
	 */
	private String startTime;

	/**
	 * The end time of the course
	 */
	private String endTime;

	/**
	 * The days the course is held
	 */
	private String days;

	/**
	 * The maximum capacity of the course
	 */
	private int capacity;

	/**
	 * The students enrolled in the course
	 */
	private ArrayList<Student> students = new ArrayList<>();

	/**
	 * The list of all courses
	 */
	private static ArrayList<Course> courses = new ArrayList<>();

	/**
	 * Constructor to create a course.
	 *
	 * @param ID of the course
	 * @param courseName name of the course
	 * @param lecturer of the course
	 * @param days the course is held
	 * @param startTime of the course
	 * @param endTime of the course
	 * @param capacity of the course
	 */
	public Course(String ID, String courseName, String lecturer, String days, String startTime, String endTime, int capacity) {
		this.courseID = ID;
		this.courseName = courseName;
		this.startTime = startTime;
		this.endTime = endTime;
		this.days = days;
		this.capacity = capacity;
		this.lecturer = lecturer;
	}

	/**
	 * Method to add a course to the list of courses
	 *
	 * @param course to add
	 */
	public static void addCourse(Course course) {
		courses.add(course);
	}

	/**
	 * Method to get the course ID
	 *
	 * @return String of course ID
	 */
	public String getCourseID(){
		return this.courseID;
	}

	/**
	 * Method to get the course name
	 *
	 * @return String of course name
	 */
	public String getCourseName(){
		return this.courseName;
	}

	/**
	 * Method to get the name of the lecturer of the course
	 *
	 * @return course lecturer
	 */
	public String getLecturer(){
		return this.lecturer;
	}

	/**
	 * Method to get the start time of the course
	 *
	 * @return String with course start time
	 */
	public String getStartTime(){
		return this.startTime;
	}

	/**
	 * Method to get the end time of the course
	 *
	 * @return String with course end time
	 */
	public String getEndTime(){
		return this.endTime;
	}

	/**
	 * Method to get the days the course is held on
	 *
	 * @return String of days the course is held on
	 */
	public String getDays(){
		return this.days;
	}

	/**
	 * Method to get the capacity of the course
	 *
	 * @return integer with course capacity
	 */
	public int getCapacity(){
		return this.capacity;
	}


	/**
	 * Method ot get list of students in the course.
	 *
	 * @return ArrayList of students in course
	 */
	public ArrayList<Student> getStudents(){
		return this.students;
	}

	/**
	 * Method to get the list of all courses
	 *
	 * @return ArrayList of all courses
	 */
	public static ArrayList<Course> getCourses(){
		return courses;
	}


	/**
	 * Method to add a student to a course
	 *
	 * @param student to add to the course
	 */
	public void addStudent (Student student) {

		// check if course is at full capacity
		if (this.students.size() + 1 <= capacity){
			// if not at capacity, add student
			this.students.add(student);
			System.out.println("The add was successful");
		}else{
			System.out.println("Add unsuccessful. The course has reached capacity.");
		}

	}

	/**
	 * Method to remove a student from a course
	 *
	 * @param student to remove
	 */
	public void removeStudent(Student student) {
		this.students.remove(student);
	}


	/**
	 * Method to check if there is a time conflict between two courses
	 *
	 * @param otherCourse to compare to
	 * @return true if there is a time conflict, false otherwise
	 */
	public boolean hasConflict(Course otherCourse) {

		// check if days overlap before checking times
		if (!daysOverlap(otherCourse)){
			return false;
		}

		// convert to local time in order to properly compare values
		LocalTime thisStart = LocalTime.parse(this.startTime);
		LocalTime thisEnd = LocalTime.parse(this.endTime);
		LocalTime otherStart = LocalTime.parse(otherCourse.getStartTime());
		LocalTime otherEnd = LocalTime.parse(otherCourse.getEndTime());

		// no conflict if this course starts when the other course ends or after
		// no conflict if this course ends when the other course starts or before
		if (!thisStart.isBefore(otherEnd) || !thisEnd.isAfter(otherStart)){
			return false;
		}

		// otherwise, there's a time conflict
		return true;
	}


	/**
	 * Method to check if the days of two courses overlap.
	 *
	 * @param otherCourse to compare to
	 * @return true if there is an overlap, false otherwise
	 */
	private boolean daysOverlap(Course otherCourse){

		String thisDays = this.days;
		String otherDays = otherCourse.getDays();

		// compare each day in the sets of days, return true if any of the days overlap
		for (int i = 0; i < thisDays.length(); i++){
			char thisDay = thisDays.charAt(i);
			for (int j = 0; j < otherDays.length(); j++){
				char otherDay = otherDays.charAt(j);

				if (thisDay == otherDay){
					return true;
				}
			}
		}

		return false;

	}

	/**
	 * Method to find a Course using a given ID
	 *
	 * @param courseID to identify the course
	 * @return the Course object found, null otherwise
	 */
	public static Course findCourse(String courseID){

		for (Course course: courses){
			if (course.getCourseID().equals(courseID.trim())){
				return course;
			}
		}
		return null;
	}

	/**
	 * Method to print all courses in the system
	 */
	public static void viewCourses(){
		for (Course course : courses){
			System.out.println(course);
		}
	}


	/**
	 * Method to print all the information of a course.
	 *
	 * @return the formatted string with course information
	 */
	@Override
	public String toString(){
		return (courseID + "|" + courseName + ", " + startTime + "-" + endTime + " on " + days +
				", with course capacity: " + capacity + ", students: " + students.size() + ", lecturer: Professor " +
				lecturer);
	}


}
