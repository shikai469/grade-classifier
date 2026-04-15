import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GradeClassifierStatementTest {

    GradeClassifier classifier = new GradeClassifier();

    @Test
    void testInvalid_negative() {
        assertEquals("Invalid", classifier.classifyGrade(-5));
    }

    @Test
    void testInvalid_over100() {
        assertEquals("Invalid", classifier.classifyGrade(105));
    }

    @Test
    void testExcellent() {
        assertEquals("Excellent", classifier.classifyGrade(95));
    }

    @Test
    void testGood() {
        assertEquals("Good", classifier.classifyGrade(80));
    }

    @Test
    void testAverage() {
        assertEquals("Average", classifier.classifyGrade(60));
    }

    @Test
    void testFail() {
        assertEquals("Fail", classifier.classifyGrade(40));
    }

    @Test
    void testClassifyAll_loopExecutes() {
        int[] scores = {95, 40};
        String[] results = classifier.classifyAll(scores);
        assertEquals(2, results.length);
    }
}