package autogradertests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.example.CourseInfo;
import org.example.ICourseInfo;

public class OutputTests {
    @Test
    @DisplayName("Verify getters and setters")
    public void testGettersAndSetters() {
        CourseInfo courseInfo = new CourseInfo();
        courseInfo.setDepartmentCode("CSC");
        courseInfo.setDepartmentName("Computer Science");
        courseInfo.setCourseNumber("101");
        courseInfo.setCourseName("Introduction to Programming");
        courseInfo.setYear(2021);
        courseInfo.setSemester("Fall");
        courseInfo.setInstructor("John Smith");

        assertEquals("CSC", courseInfo.getDepartmentCode());
        assertEquals("Computer Science", courseInfo.getDepartmentName());
        assertEquals("101", courseInfo.getCourseNumber());
        assertEquals("Introduction to Programming", courseInfo.getCourseName());
        assertEquals(2021, courseInfo.getYear());
        assertEquals("Fall", courseInfo.getSemester());
        assertEquals("John Smith", courseInfo.getInstructor());
    }

    @Test
    @DisplayName("Verify Actual Output")
    public void testActualOutput() {
        CourseInfo courseInfo = new CourseInfo();
        courseInfo.setDepartmentCode("CSE");
        courseInfo.setDepartmentName("Computer Science and Engineering");
        courseInfo.setCourseNumber("220");
        courseInfo.setCourseName("Object Oriented Programming");
        courseInfo.setYear(2025);
        courseInfo.setSemester("Spring");
        courseInfo.setInstructor("Nathan Russell");

        String expectedOutput = "Course Information:\n";
        expectedOutput += "\tDepartment: CSE - Computer Science and Engineering\n";
        expectedOutput += "\tCourse: 220 - Object Oriented Programming\n";
        expectedOutput += "\tYear: 2025\n";
        expectedOutput += "\tSemester: Spring\n";
        expectedOutput += "\tInstructor: Nathan Russell\n";

        //verify the print output of main method

    }

    @Test
    @DisplayName("Verify Class Implements ICourseInfo Interface")
    public void testImplementsICourseInfo() {
        CourseInfo courseInfo = new CourseInfo();
        assertTrue(courseInfo instanceof org.example.ICourseInfo);
    }
}
