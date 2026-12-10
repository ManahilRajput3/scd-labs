package com.hitms.lms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FineCalculatorTest {

    private final FineCalculator calculator = new FineCalculator();

    @Test
    void noFineInsideGracePeriod() {
        assertEquals(0.0, calculator.calculateFine(3));
    }

    @Test
    void fineGrowsPerDay() {
        assertEquals(3.75, calculator.calculateFine(8));
    }

    @Test
    void fineIsCappedAtMaximum() {
        assertEquals(15.0, calculator.calculateFine(60));
    }
}
