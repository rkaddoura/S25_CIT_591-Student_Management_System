
package roles;
import static org.junit.jupiter.api.Assertions.*;
import courses.Course;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Unit testing class for Professor
 *
 * @author Razan Kaddoura and Luke Kramer
 */
class ProfessorTest {
    private Course c1, c2, c3, c4, c5, c6;
    private Student s1, s2;
    private Professor p1, p2, p3, p4, p5, p6;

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

        Map<Course, String> grades = new HashMap<>();
        grades.put(c1, "A");

        s1 = new Student(1, "StudentName1",  "testStudent01", "password590", grades);
        s2 = new Student(2, "StudentName2",  "testStudent02",  "password590",grades);
        Student.addStudent(s1);
        Student.addStudent(s2);

        p1 = new Professor("Clayton Greenberg", 1, "Greenberg", "password590");
        p2 = new Professor("Harry Smith", 2, "Smith", "password590");
        p3 = new Professor("Stephanie Weirich", 3, "Weirich", "password590");
        p4 = new Professor("Rajiv Gandhi" ,4, "Gandhi", "password590");
        p5 = new Professor("Val Breazu Tannen", 5, "Tannen", "password590");
        p6 = new Professor("Swapneel Sheth", 6, "Sheth", "password590");
        Professor.addProf(p1);
        Professor.addProf(p2);
        Professor.addProf(p3);
        Professor.addProf(p4);
        Professor.addProf(p5);
        Professor.addProf(p6);

    }


    @AfterEach
    void tearDown(){
        Course.getCourses().clear();
        Student.getStudents().clear();
        Professor.getProfessors().clear();
    }



    @Test
    void testProfessor() {

        // test constructing a Professor
        Professor professor = new Professor("name", 10, "username", "password");
        assertEquals("name", professor.getName());
        assertEquals(10, professor.getID());
        assertEquals("username", professor.getUsername());
        assertEquals("password", professor.getPassword());

        // test constructing a Professor and storing as a User
        User actuallyProfessor = new Professor("name", 10, "username", "password");
        assertEquals(Professor.class, actuallyProfessor.getClass());
    }

    @Test
    void testAddProf() {

        // test adding a professor
        Professor.getProfessors().clear();
        assertEquals(0, Professor.getProfessors().size());
        Professor.addProf(p1);
        assertEquals(1, Professor.getProfessors().size());

        // test adding multiple professors
        Professor.getProfessors().clear();
        assertEquals(0, Professor.getProfessors().size());
        Professor.addProf(p1);
        Professor.addProf(p2);
        Professor.addProf(p3);
        Professor.addProf(p4);
        Professor.addProf(p5);
        assertEquals(5, Professor.getProfessors().size());
        assertEquals(p1, Professor.getProfessors().get(0));

    }


    @Test
    void testGetProfessorWithID() {

        // test getting professor with ID
        assertEquals(p1, Professor.getProfessorWithID(1));
        assertEquals(p2, Professor.getProfessorWithID(2));
        assertEquals(p3, Professor.getProfessorWithID(3));

        // test getting professor with invalid ID
        assertEquals(null, Professor.getProfessorWithID(7));
        assertEquals(null, Professor.getProfessorWithID(0));
        assertEquals(null, Professor.getProfessorWithID(-1));
        assertEquals(null, Professor.getProfessorWithID(2345234));
    }

    @Test
    void testGetProfessorWithUsername() {

        // test getting professor with valid username
        assertEquals(p1, Professor.getProfessorWithUsername("Greenberg"));
        assertEquals(p2, Professor.getProfessorWithUsername("Smith"));
        assertEquals(p3, Professor.getProfessorWithUsername("Weirich"));

        // test getting professor with invalid username returns null
        assertEquals(null, Professor.getProfessorWithUsername("NOT A REAL PROFESSOR"));
        assertEquals(null, Professor.getProfessorWithUsername("SMITH"));


    }

    @Test
    void testGetProfessorCourses() {

        // test getting professor classes
        assertEquals(ArrayList.class, p1.getProfessorCourses().getClass());
        assertEquals(1, p1.getProfessorCourses().size());

        // test getting classes after adding more
        Course c7 = new Course("1", "class 1", "Clayton Greenberg", "M", "10:00", "11:00", 72);
        Course c8 = new Course("2", "class 2", "Clayton Greenberg", "W", "10:00", "11:00", 72);
        Course c9 = new Course("3", "class 3", "Clayton Greenberg", "F", "10:00", "11:00", 72);
        Course.addCourse(c7);
        Course.addCourse(c8);
        Course.addCourse(c9);
        assertEquals(4, p1.getProfessorCourses().size());

    }

}