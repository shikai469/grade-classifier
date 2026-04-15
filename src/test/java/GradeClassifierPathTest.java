import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class GradeClassifierPathTest {

    GradeClassifier classifier = new GradeClassifier();

    @Test
    void path_invalid() {
        assertEquals("Invalid", classifier.classifyGrade(-1));
    }

    @Test
    void path_excellent() {
        assertEquals("Excellent", classifier.classifyGrade(100));
    }

    @Test
    void path_good() {
        assertEquals("Good", classifier.classifyGrade(75));
    }

    @Test
    void path_average() {
        assertEquals("Average", classifier.classifyGrade(50));
    }

    @Test
    void path_fail() {
        assertEquals("Fail", classifier.classifyGrade(0));
    }

    @Test
    void path_boundary_90() {
        assertEquals("Excellent", classifier.classifyGrade(90));
    }

    @Test
    void path_boundary_89() {
        assertEquals("Good", classifier.classifyGrade(89));
    }

    @Test
    void path_boundary_50() {
        assertEquals("Average", classifier.classifyGrade(50));
    }

    @Test
    void path_boundary_49() {
        assertEquals("Fail", classifier.classifyGrade(49));
    }

    @Test
    void path_loop_zero_times() {
        String[] results = classifier.classifyAll(new int[]{});
        assertEquals(0, results.length);
    }

    @Test
    void path_loop_multiple_times() {
        int[] scores = {100, 75, 50, 0, -1};
        String[] results = classifier.classifyAll(scores);
        assertArrayEquals(
                new String[]{"Excellent", "Good", "Average", "Fail", "Invalid"},
                results
        );
    }
}