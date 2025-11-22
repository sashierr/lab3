package skhair_lab3;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class Gradebooktest {

    private GradeBook gb1;
    private GradeBook gb2;

    /** Setup two gradebooks with capacity 5 */
    @BeforeEach
    void setUp() throws Exception {
        gb1 = new GradeBook(5);
        gb2 = new GradeBook(5);

        // Add scores to gb1
        gb1.addScore(100);
        gb1.addScore(94);
        gb1.addScore(78);
        gb1.addScore(93);

        // Add scores to gb2
        gb2.addScore(73);
        gb2.addScore(95);
        gb2.addScore(53);
        gb2.addScore(64);
    }

    /** Reset gradebooks after each test */
    @AfterEach
    void tearDown() throws Exception {
        gb1 = null;
        gb2 = null;
    }

    /** Test addScore and toString */
    @Test
    void testAddScore() {
        gb1.addScore(82); // 5th score
        gb2.addScore(88); // 5th score
        assertEquals("100.0 94.0 78.0 93.0 82.0 ", gb1.toString());
        assertEquals("73.0 95.0 53.0 64.0 88.0 ", gb2.toString());
        assertEquals(5, gb1.getScoreSize());
        assertEquals(5, gb2.getScoreSize());
    }

    /** Test sum */
    @Test
    void testSum() {
        assertEquals(365, gb1.sum(), 0.001); // 100+94+78+93
        assertEquals(285, gb2.sum(), 0.001); // 73+95+53+64
    }

    /** Test minimum */
    @Test
    void testMinimum() {
        assertEquals(78, gb1.minimum(), 0.001);
        assertEquals(53, gb2.minimum(), 0.001);
    }

    /** Test finalScore (sum minus minimum) */
    @Test
    void testFinalScore() {
        assertEquals(287, gb1.finalScore(), 0.001); // 365 - 78
        assertEquals(232, gb2.finalScore(), 0.001); // 285 - 53
    }

    /** Test getScoreSize */
    @Test
    void testGetScoreSize() {
        assertEquals(4, gb1.getScoreSize());
        assertEquals(4, gb2.getScoreSize());
    }

    /** Test toString without extra scores */
    @Test
    void testToString() {
        assertEquals("100.0 94.0 78.0 93.0 ", gb1.toString());
        assertEquals("73.0 95.0 53.0 64.0 ", gb2.toString());
    }
}
