package roles;
import courses.Course;

/**
 * Abstract class containing attributes of the user in the Student Management System
 *
 * @author Razan Kaddoura and Luke Kramer
 */
public abstract class User {


	/**
	 * The user's name.
	 */
	private String name;

	/**
	 * The user's ID
	 */
	private int ID;

	/**
	 * The username for the account
	 */
	private String username;

	/**
	 * The password for the account
	 */
	private String password;

	/**
	 * Constructor to create a user.
	 *
	 * @param name of the user
	 * @param ID of the user
	 * @param username of the user
	 * @param password of the user
	 */
	public User(String name, int ID, String username, String password) {

		// set variables
		this.name = name;
		this.ID = ID;
		this.username = username;
		this.password = password;
	}


	/**
	 * Method to get user's name
	 *
	 * @return string containing user's name
	 */
	public String getName(){
		return this.name;
	}

	/**
	 * Method to get user's username
	 *
	 * @return string containing user's username
	 */
	public String getUsername(){
		return this.username;
	}

	/**
	 * Method to get user's password
	 *
	 * @return string containing user's password
	 */
	public String getPassword(){
		return this.password;
	}

	/**
	 * Method to get user's ID
	 *
	 * @return user ID as a String
	 */
	public int getID(){
		return this.ID;
	}



	/**
	 * Method to be overridden in subclasses Admin, Student, and Professor
	 */
	public abstract void displayMenu();

	/**
	 * Method to view all courses in the system from user's portal.
	 */
	public void viewAllCourses(){
		Course.viewCourses();
	}

}

