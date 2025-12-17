package roles;

import static org.junit.jupiter.api.Assertions.*;

import courses.Course;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

/**
 * Unit testing class for Student
 *
 * @author Razan Kaddoura and Luke Kramer
 */
class StudentTest {

    private Course c1, c2, c3, c4, c5, c6;
    private Student s1, s2;
    private Map<Course, String> grades;

    @BeforeEach
    void setUp() {
        c1 = new Course("CIT590", "Programming Languages and Techniques", "Brandon L Krakowsky", "MW", "16:30", "18:00", 110);
        c2 = new Course("CIT591", "Introduction to Software Development", "Arvind Bhusnurmath", "MW", "12:00","13:30", 120);
        c3 = new Course("CIT592", "Mathematical Foundations of Computer Science", "Clayton Greenberg", "TR", "10:00", "11:00", 72);
        c4 = new Course("CIT593", "Introduction to Computer Systems", "Thomas Joseph Farmer", "MWF" ,"10:30","12:00", 72);
        c5 = new Course("CIT594", "Data Structures and Sofware Design", "Eric Noel Fouh Mbindi", "TR", "10:30", "12:00", 72);
        c6 = new Course("CIT595", "Computer Systems Programming",  "Insup Lee", "TR", "09:00", "10:30", 72);
        Course.addCourse(c1);
        Course.addCourse(c2);
        Course.addCourse(c3);
        Course.addCourse(c4);
        Course.addCourse(c5);
        Course.addCourse(c6);

        grades = new HashMap<>();
        grades.put(c1, "A");

        s1 = new Student(1, "StudentName1",  "testStudent01", "password590", grades);
        s2 = new Student(2, "StudentName2",  "testStudent02",  "password590",grades);
        Student.addStudent(s1);
        Student.addStudent(s2);

    }

    @AfterEach
    void tearDown(){
        Course.getCourses().clear();
        Student.getStudents().clear();
    }

    @Test
    void testStudent() {


        // test creating a student
        Student newStudent = new Student(1, "StudentName", "username", "password", grades);
        assertEquals(1, newStudent.getID());
        assertEquals("StudentName", newStudent.getName());
        assertEquals("username", newStudent.getUsername());
        assertEquals("password", newStudent.getPassword());
        assertEquals(grades, newStudent.getCourseGrades());


        // test creating student with multiple grades
        Map<Course, String> multiGrades = new HashMap<>();
        multiGrades.put(c1, "A");
        multiGrades.put(c2, "A");
        multiGrades.put(c3, "B");
        multiGrades.put(c4, "A");

        Student newStudent2 = new Student(2, "StudentName", "username", "password", multiGrades);
        assertEquals(HashMap.class, newStudent2.getCourseGrades().getClass());
        assertEquals("A", newStudent2.getCourseGrades().get(c1));
        assertEquals("B", newStudent2.getCourseGrades().get(c3));

    }

    @Test
    void testAddStudent() {


        Student.getStudents().clear();

        // Test Adding 1 Student
        assertEquals(0, Student.getStudents().size());
        Student.addStudent(s1);
        assertEquals(1, Student.getStudents().size());
        assertEquals(1, Student.getStudents().get(0).getID());


        // Test Adding Multiple Students
        Student.addStudent(s2);
        Student s3 = new Student(3, "name", "username", "password", null);
        Student.addStudent(s3);
        assertEquals(3, Student.getStudents().size());
        assertEquals(s1, Student.getStudents().get(0));
        assertEquals(s2, Student.getStudents().get(1));
        assertEquals(s3, Student.getStudents().get(2));
    }

    @Test
    void testGetStudentWithID() {

        // get student with ID
        assertEquals(s1, Student.getStudentWithID(1));
        assertEquals(s2, Student.getStudentWithID(2));

        // get student with invalid ID returns null;
        assertEquals(null, Student.getStudentWithID(99));
        assertEquals(null, Student.getStudentWithID(-1));
        assertEquals(null, Student.getStudentWithID(0));


    }

    @Test
    void testGetStudentWithUsername() {

        // get student with username
        assertEquals(s1, Student.getStudentWithUsername("testStudent01"));
        assertEquals(s2, Student.getStudentWithUsername("testStudent02"));

        // get student with invalid username returns null;
        assertEquals(null, Student.getStudentWithUsername("testStudent03"));
        assertEquals(null, Student.getStudentWithUsername("NOTAREALUSERNAME"));
        assertEquals(null, Student.getStudentWithUsername("TESTSTUDENT01"));
        assertEquals(null, Student.getStudentWithUsername("test Student01"));

    }

    @Test
    void testAddCourse() {

        // test adding a course with no conflicts
        assertTrue(s1.addCourse("CIT591"));
        assertTrue(s1.addCourse("CIT595"));

        // adding a course student already has grade for returns false
        assertFalse(s1.addCourse("CIT590"));

        // test adding the same course again
        assertFalse(s1.addCourse("CIT595"));

        // test adding a course with a conflict
        assertFalse(s1.addCourse("CIT592"));



    }

    @Test
    void testDropCourse() {

        s1.addCourse("CIT591");
        s1.addCourse("CIT595");

        // test dropping courses
        assertTrue(s1.dropCourse("CIT591"));
        assertTrue(s1.dropCourse("CIT595"));

        // test dropping course when already removed
        assertFalse(s1.dropCourse("CIT591"));
        assertFalse(s1.dropCourse("CIT595"));

        // test dropping course that never existed
        assertFalse(s1.dropCourse("FAKECOURSE"));

    }

}