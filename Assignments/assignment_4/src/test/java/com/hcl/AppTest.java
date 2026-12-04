
package com.hcl;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {

    @Test
    void testCalculateAverage() {

        int[] marks = {80, 90, 70};

        double result = App.calculateAverage(marks);

        assertEquals(80.0, result, 0.001);
    }

    @Test
    void testSingleMark() {

        int[] marks = {90};

        double result = App.calculateAverage(marks);

        assertEquals(90.0, result, 0.001);
    }
}
