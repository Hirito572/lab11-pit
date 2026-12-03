package mn.edu.must.sqat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScholarshipCalculatorTest {

    ScholarshipCalculator calc;

    @BeforeEach
    void setUp() {
        calc = new ScholarshipCalculator();
    }

    // B1 tests

    @Test
    void letterGrade_returnsSomethingForAllRanges() {
        assertEquals("A", calc.letterGrade(95));
        assertEquals("B", calc.letterGrade(85));
        assertEquals("C", calc.letterGrade(75));
        assertEquals("D", calc.letterGrade(65));
        assertEquals("F", calc.letterGrade(30));
    }

    @Test
    void letterGrade_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.letterGrade(-1));
        assertThrows(IllegalArgumentException.class,
                () -> calc.letterGrade(101));
    }

    @Test
    void gpa_isAlwaysInRange() {
        assertEquals(3.5, calc.gpa(new double[]{95, 85}), 0.001);
        assertEquals(1.5, calc.gpa(new double[]{75, 65}), 0.001);
        assertEquals(0.0, calc.gpa(new double[]{40}), 0.001);
    }

    @Test
    void gpa_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.gpa(null));
        assertThrows(IllegalArgumentException.class,
                () -> calc.gpa(new double[]{}));
    }

    @Test
    void scholarship_isAlwaysValidPercent() {
        assertEquals(100, calc.scholarship(3.9, 16, false));
        assertEquals(70, calc.scholarship(3.5, 13, false));
        assertEquals(50, calc.scholarship(3.1, 5, false));
        assertEquals(0, calc.scholarship(2.0, 1, false));
        assertEquals(0, calc.scholarship(4.0, 20, true));
    }

    @Test
    void scholarship_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.scholarship(4.1, 10, false));
        assertThrows(IllegalArgumentException.class,
                () -> calc.scholarship(3.0, -1, false));
        assertThrows(IllegalArgumentException.class,
        () -> calc.scholarship(-0.1, 15, false));
    }

    

    // B2: Letter grade boundary tests

    @Test
    void letterGrade_boundaryValues() {
        assertEquals("F", calc.letterGrade(0));
        assertEquals("F", calc.letterGrade(59.99));
        assertEquals("D", calc.letterGrade(60));
        assertEquals("D", calc.letterGrade(69.99));
        assertEquals("C", calc.letterGrade(70));
        assertEquals("C", calc.letterGrade(79.99));
        assertEquals("B", calc.letterGrade(80));
        assertEquals("B", calc.letterGrade(89.99));
        assertEquals("A", calc.letterGrade(90));
        assertEquals("A", calc.letterGrade(100));
    }

    @Test
    void gpa_invalidScores_throw() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.gpa(new double[]{-1}));
        assertThrows(IllegalArgumentException.class,
                () -> calc.gpa(new double[]{101}));
    }

    @Test
    void gpa_calculatesMixedGradesCorrectly() {
        assertEquals(2.0,
                calc.gpa(new double[]{95, 85, 75, 65, 40}), 0.001);
        assertEquals(4.0,
                calc.gpa(new double[]{90, 95, 100}), 0.001);
        assertEquals(3.5,
                calc.gpa(new double[]{95, 85}), 0.001);
    }

    // B2: Scholarship condition boundaries

    @Test
    void scholarship_boundaryValues() {
        assertEquals(100, calc.scholarship(3.8, 15, false));
        assertEquals(70, calc.scholarship(3.4, 12, false));
        assertEquals(50, calc.scholarship(3.0, 0, false));
        assertEquals(0, calc.scholarship(2.99, 20, false));
    }

    @Test
    void scholarship_firstRuleConditions_areCheckedIndependently() {
        assertEquals(70, calc.scholarship(3.79, 15, false));
        assertEquals(70, calc.scholarship(3.8, 14, false));
    }

    @Test
    void scholarship_secondRuleConditions_areCheckedIndependently() {
        assertEquals(50, calc.scholarship(3.39, 12, false));
        assertEquals(50, calc.scholarship(3.4, 11, false));
    }

    @Test
    void scholarship_violationAlwaysReturnsZero() {
        assertEquals(0, calc.scholarship(4.0, 20, true));
        assertEquals(0, calc.scholarship(3.8, 15, true));
        assertEquals(0, calc.scholarship(3.0, 12, true));
    }

    @Test
    void scholarship_validInputBoundaries() {
        assertEquals(0, calc.scholarship(0.0, 0, false));
        assertEquals(100, calc.scholarship(4.0, 15, false));
    }
}
