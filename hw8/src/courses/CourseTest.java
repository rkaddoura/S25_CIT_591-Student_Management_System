package courses;
import static org.junit.jupiter.api.Assertions.*;
import roles.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;

/**
 * Unit testing class for Course
 * @author Razan Kaddoura and Luke Kramer
 */
class CourseTest {

    private Course c1, c2, c3, c4, c5, c6;
    private Student s1, s2;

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

    }

    @AfterEach
    void tearDown(){
        Course.getCourses().clear();
        Student.getStudents().clear();
    }

    @Test
    void testCourse() {

        // test creating a course
        Course testCourse = new Course("TESTID", "TESTNAME", "TESTPROF", "MWF", "09:00", "10:20", 100);
        assertEquals("TESTID", testCourse.getCourseID());
        assertEquals("TESTNAME", testCourse.getCourseName());
        assertEquals("TESTPROF", testCourse.getLecturer());
        assertEquals("MWF", testCourse.getDays());
        assertEquals("09:00", testCourse.getStartTime());
        assertEquals("10:20", testCourse.getEndTime());
        assertEquals(100, testCourse.getCapacity());

        // test creating another course and comparing
        Course testCourse2 = new Course("TESTID2", "TESTNAME2", "TESTPROF2", "TR", "09:00", "10:20", 99);
        assertEquals("TESTID2", testCourse2.getCourseID());
        assertEquals(testCourse.getStartTime(), testCourse2.getStartTime());
        assertEquals(testCourse.getEndTime(), testCourse2.getEndTime());
        assertNotEquals(testCourse.getCourseName(), testCourse2.getCourseName());
        assertTrue(testCourse.getCapacity() >testCourse2.getCapacity());

    }

    @Test
    void testAddCourse(){

        // test adding a course
        Course testCourse = new Course("TESTID", "TESTNAME", "TESTPROF", "MWF", "09:00", "10:20", 100);
        assertEquals(6, Course.getCourses().size());
        Course.addCourse(testCourse);
        assertEquals(7, Course.getCourses().size());
        assertEquals("TESTID", Course.getCourses().get(6).getCourseID());

        // test adding multiple courses
        Course testCourse2 = new Course("TESTID2", "TESTNAME2", "TESTPROF2", "TR", "09:00", "10:20", 99);
        Course testCourse3 = new Course("TESTID3", "TESTNAME3", "TESTPROF3", "TR", "09:00", "10:20", 99);
        Course testCourse4 = new Course("TESTID4", "TESTNAME4", "TESTPROF4", "TR", "09:00", "10:20", 99);
        Course testCourse5 = new Course("TESTID5", "TESTNAME5", "TESTPROF5", "TR", "09:00", "10:20", 99);
        Course.addCourse(testCourse2);
        Course.addCourse(testCourse3);
        Course.addCourse(testCourse4);
        Course.addCourse(testCourse5);

        assertEquals(11, Course.getCourses().size());
        assertEquals("TESTID5", Course.getCourses().get(10).getCourseID());
    }

    @Test
    void testAddStudent() {

        //Test adding student not at capacity
        Course testCourse = new Course("TESTID", "TESTNAME", "TESTPROF", "MWF", "09:00", "10:20", 100);
        Student testStudent0 = new Student(8, "name", "username", "password", null);

        assertEquals(0, testCourse.getStudents().size());
        testCourse.addStudent(testStudent0);
        assertEquals(1, testCourse.getStudents().size());
        assertEquals(8, testCourse.getStudents().get(0).getID());

        // Test adding student over capacity
        Course testCourseLowCap = new Course("TESTID", "TESTNAME", "TESTPROF", "MWF", "09:00", "10:20", 1);
        Student testStudent1 = new Student(1, "name", "username", "password", null);
        assertEquals(0, testCourseLowCap.getStudents().size());
        testCourseLowCap.addStudent(testStudent1);
        assertEquals(1, testCourseLowCap.getStudents().size());
        Student testStudent2 = new Student(1, "name", "username", "password", null);
        testCourseLowCap.addStudent(testStudent2);
        assertEquals(1, testCourseLowCap.getStudents().size());

    }

    @Test
    void testRemoveStudent(){

        // course should be empty
        assertEquals(0, c2.getStudents().size());
        c2.addStudent(s1);
        c2.addStudent(s2);
        // course should have two students
        assertEquals(2, c2.getStudents().size());

        // course should have one student after one removal
        c2.removeStudent(s2);
        assertEquals(1, c2.getStudents().size());

        // try removing the same student again shouldn't change students enrolled
        c2.removeStudent(s2);
        assertEquals(1, c2.getStudents().size());

    }

    @Test
    void testHasConflict(){
        // courses with overlapping days, but not times
        assertFalse(c1.hasConflict(c2));

        // course with overlapping times, but not days
        assertFalse(c3.hasConflict(c4));

        // no overlapping days or times
        assertFalse(c1.hasConflict(c3));

        // courses with overlapping days and times
        assertTrue(c5.hasConflict(c3));

        //share a time at the hour change
        assertFalse(c5.hasConflict(c6));


    }


    @Test
    void testFindCourse(){
        //non-existing course
        assertNull(Course.findCourse("CIS121"));

        // existing-course
        assertEquals(c1, Course.findCourse("CIT590"));

    }

    @Test
    void testToString(){
        assertEquals("CIT590|Programming Languages and Techniques, 16:30-18:00 on MW, with course capacity: 110, " +
                "students: 0, lecturer: Professor Brandon L Krakowsky", c1.toString());
    }

}
