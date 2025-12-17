
package roles;

import static org.junit.jupiter.api.Assertions.*;
import courses.Course;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;

/**
 * Unit testing class for Admin
 *
 * @author Razan Kaddoura and Luke Kramer
 */
class AdminTest {

    private Course c1, c2, c3, c4, c5, c6;
    private Student s1, s2;
    private Professor p1, p2, p3, p4, p5, p6;
    private Admin a1, a2, a3;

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
        p3 = new Professor("Stephanie Weirich", 3, " Weirich", "password590");
        p4 = new Professor("Rajiv Gandhi" ,4, "Gandhi", "password590");
        p5 = new Professor("Val Breazu Tannen", 5, "Tannen", "password590");
        p6 = new Professor("Swapneel Sheth", 6, "Sheth", "password590");
        Professor.addProf(p1);
        Professor.addProf(p2);
        Professor.addProf(p3);
        Professor.addProf(p4);
        Professor.addProf(p5);
        Professor.addProf(p6);

        a1 = new Admin(1, "admin", "admin01", "password590");
        a2 = new Admin(2, "admin", "admin02", "password590");
        a3 = new Admin(3, "admin", "admin03", "password590");
        Admin.addAdmin(a1);
        Admin.addAdmin(a2);
        Admin.addAdmin(a3);

    }


    @AfterEach
    void tearDown(){
        Course.getCourses().clear();
        Student.getStudents().clear();
        Professor.getProfessors().clear();
        Admin.getAdmins().clear();
    }



    @Test
    void testAdmin() {

        // test create admin
        Admin admin = new Admin(10, "admin", "username", "password");
        assertEquals(10, admin.getID());
        assertEquals("admin", admin.getName());
        assertEquals("username", admin.getUsername());
        assertEquals("password", admin.getPassword());

        // test create admin and store in user
        User stillAdmin = new Admin(11, "admin", "username", "password");
        assertEquals(Admin.class, stillAdmin.getClass());

    }


    @Test
    void testAddAdmin() {

        Admin.getAdmins().clear();

        // test adding an admin
        assertEquals(0, Admin.getAdmins().size());
        Admin.addAdmin(a1);
        assertEquals(1, Admin.getAdmins().size());

        // test adding multiple admins

        Admin.getAdmins().clear();

        assertEquals(0, Admin.getAdmins().size());
        Admin.addAdmin(a1);
        Admin.addAdmin(a2);
        Admin.addAdmin(a3);
        assertEquals(3, Admin.getAdmins().size());
        assertEquals(a1, Admin.getAdmins().get(0));
        assertEquals(a2, Admin.getAdmins().get(1));
        assertEquals(a3, Admin.getAdmins().get(2));
    }


    @Test
    void testAddCourse() {

        // test adding a course
        assertTrue(a1.addCourse("COURSEID", "COURSENAME", 1, "M", "19:00", "20:00", 22));
        assertTrue(a1.addCourse("COURSEID2", "COURSENAME2", 1, "F", "19:00", "20:00", 22));


        // test adding a course with professor conflict should fail
        assertFalse(a1.addCourse("COURSEID3", "COURSENAME3", 1, "F", "19:00", "20:00", 22));
    }


    @Test
    void testDeleteCourse() {

        // test deleting valid course
        assertEquals(c3, Course.findCourse("CIT592"));
        assertEquals(6, Course.getCourses().size());
        a1.deleteCourse("CIT592");
        assertEquals(5, Course.getCourses().size());
        assertEquals(null, Course.findCourse("CIT592"));

        // test deleting course twice doesn't do anything
        a1.deleteCourse("CIT592");
        a1.deleteCourse("CIT592");
        assertEquals(5, Course.getCourses().size());

        // test deleting course which never existed doesn't do anything
        a1.deleteCourse("INVALID COURSE ID");
        assertEquals(5, Course.getCourses().size());

    }


    @Test
    void testAddStudent() {

        // test adding 1 student
        Student.getStudents().clear();
        assertEquals(0, Student.getStudents().size());
        a1.addStudent(1, "StudentName1",  "testStudent01", "password590", null);
        assertEquals(1, Student.getStudents().size());

        // test adding multiple students
        Student.getStudents().clear();
        assertEquals(0, Student.getStudents().size());
        a1.addStudent(1, "StudentName1",  "testStudent01", "password590", null);
        a1.addStudent(2, "StudentName1",  "testStudent01", "password590", null);
        a1.addStudent(3, "StudentName1",  "testStudent01", "password590", null);
        a1.addStudent(4, "StudentName1",  "testStudent01", "password590", null);
        a1.addStudent(5, "StudentName1",  "testStudent01", "password590", null);
        assertEquals(5, Student.getStudents().size());
        assertEquals(1, Student.getStudents().get(0).getID());
    }


    @Test
    void testDeleteStudent() {

        // test deleting a student
        assertEquals(2, Student.getStudents().size());
        a1.deleteStudent(1);
        assertEquals(1, Student.getStudents().size());
        a1.deleteStudent(2);
        assertEquals(0, Student.getStudents().size());

        // test deleting a student that doesn't exist doesn't do anything
        a1.addStudent(1, "StudentName1",  "testStudent01", "password590", null);
        a1.addStudent(2, "StudentName1",  "testStudent01", "password590", null);
        a1.addStudent(3, "StudentName1",  "testStudent01", "password590", null);
        a1.addStudent(4, "StudentName1",  "testStudent01", "password590", null);
        a1.addStudent(5, "StudentName1",  "testStudent01", "password590", null);

        assertEquals(5, Student.getStudents().size());
        a1.deleteStudent(6);
        a1.deleteStudent(-1);
        a1.deleteStudent(45);
        assertEquals(5, Student.getStudents().size());

    }


    @Test
    void testAddProfessor() {

        // test adding 1 professor
        Professor.getProfessors().clear();
        assertEquals(0, Professor.getProfessors().size());
        a1.addProfessor(0, null, null, null);
        assertEquals(1, Professor.getProfessors().size());

        // test adding multiple professors
        Professor.getProfessors().clear();
        assertEquals(0, Professor.getProfessors().size());
        a1.addProfessor(0, null, null, null);
        a1.addProfessor(1, null, null, null);
        a1.addProfessor(2, null, null, null);
        a1.addProfessor(3, null, null, null);
        a1.addProfessor(4, null, null, null);
        assertEquals(5, Professor.getProfessors().size());
        assertEquals(4, Professor.getProfessors().get(4).getID());
    }


    @Test
    void testDeleteProfessor() {

        // test deleting professor
        assertEquals(6, Professor.getProfessors().size());
        assertEquals(p6, Professor.getProfessorWithID(6));
        a1.deleteProfessor(6);
        assertEquals(5, Professor.getProfessors().size());
        assertEquals(null, Professor.getProfessorWithID(6));

        // test deleting professor multiple times doesn't do anything
        a1.deleteProfessor(6);
        a1.deleteProfessor(6);
        a1.deleteProfessor(6);
        assertEquals(5, Professor.getProfessors().size());
        assertEquals(null, Professor.getProfessorWithID(6));

        // test deleting invalid professor doesn't do anything
        a1.deleteProfessor(7);
        a1.deleteProfessor(-1);
        a1.deleteProfessor(23423);
        a1.deleteProfessor(0);
        assertEquals(5, Professor.getProfessors().size());
        assertEquals(null, Professor.getProfessorWithID(6));

    }


}