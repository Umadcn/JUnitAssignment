package hexawareJunitPractice.PracticeJunit;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class AppTest {

    @Test
    void testApp() {
        assertTrue(true);
    }
    
    StudentService service = new StudentService();
    
 // ✅ TC_01 - getMarks()
    @Test
    void testMarks() {
        assertEquals(80, service.getMarks());
    }

    // ✅ TC_02 - getName()
    @Test
    void testName() {
        assertNotNull(service.getName());
    }

    // ✅ TC_03 - getCity()
    @Test
    void testCity() {
        assertNull(service.getCity());
    }

    // ✅ TC_04 - isPassed() TRUE
    @Test
    void testPassCondition() {
        assertTrue(service.isPassed(50));
    }

    // ✅ TC_05 - isPassed() FALSE
    @Test
    void testFailCondition() {
        assertFalse(service.isPassed(30));
    }

    // ⭐ BONUS - getGrade()

    @Test
    void testGradeA() {
        assertEquals("A", service.getGrade(95));
    }

    @Test
    void testGradeB() {
        assertEquals("B", service.getGrade(70));
    }

    @Test
    void testGradeC() {
        assertEquals("C", service.getGrade(50));
    }

    // ⭐ Boundary tests (important 🔥)

    @Test
    void testGradeBoundaryA() {
        assertEquals("A", service.getGrade(90));
    }

    @Test
    void testGradeBoundaryB() {
        assertEquals("B", service.getGrade(60));
    }
    
    
}