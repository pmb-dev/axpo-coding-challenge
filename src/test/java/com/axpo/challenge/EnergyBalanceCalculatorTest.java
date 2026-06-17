package com.axpo.challenge;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EnergyBalanceCalculatorTest {

    private EnergyBalanceCalculator calculator;
    private List<EnergyReading> testReadings;

    @BeforeEach
    public void setUp(){
        testReadings = new ArrayList<>();
    }

    //  UNIT TESTS FOR isBalanced

    // Test in case the balance is perfect (total == target)
    @Test
    public void testIsBalancedPerfect(){
        testReadings.add(new EnergyReading(LocalDateTime.now(), 50, "Source1"));
        testReadings.add(new EnergyReading(LocalDateTime.now(), 50, "Source2"));
        calculator = new EnergyBalanceCalculator(testReadings, 100.0); // 50+50 = 100

        assertTrue(calculator.isBalanced(), "Must be true for a perfect balance (100 == 100)");
    }

    // Test in case the balance is in the range but not perfect
    @Test
    public void testIsBalancedWithinRange(){
        testReadings.add(new EnergyReading(LocalDateTime.now(), 104, "Source1"));
        // 100 * 0.05 = 5 margin -> Range [95,105] -> 104 is balanced
        calculator = new EnergyBalanceCalculator(testReadings, 100.0);

        assertTrue(calculator.isBalanced(), "Must be true because 104 is in the +5% range of 100");
    }

    // Test in case the balance is out of range
    @Test
    public void testIsBalancedOutsideRange(){
        testReadings.add(new EnergyReading(LocalDateTime.now(), 106, "Source1"));
        // 100 * 0.05 = 5 margin -> Range [95,105] -> 106 is not balanced
        calculator = new EnergyBalanceCalculator(testReadings, 100.0);

        assertFalse(calculator.isBalanced(), "Must be false because 106 is not in the +5% range of 100");
    }

    // Test in case the readings list is empty
    @Test
    public void testIsBalancedWithEmptyList(){
        // We do not have readings, so total will be 0 while target is 100
        calculator = new EnergyBalanceCalculator(testReadings, 100.0);

        assertFalse(calculator.isBalanced(), "Must be false because 0 is not in the +5% range of 100");
    }

    // Test in case null values are added
    @Test
    public void testIsBalancedWithNullValues(){
        testReadings.add(null);
        testReadings.add(new EnergyReading(LocalDateTime.now(), 100, "Source1"));
        // Total 100 because the reading null must be ignored
        calculator = new EnergyBalanceCalculator(testReadings, 100.0);

        assertTrue(calculator.isBalanced(), "Must ignore null values and return true (100 == 100)");
    }

    //  UNIT TESTS FOR getAverageProduction()

    // Test in normal conditions
    @Test
    public void testAverageProductionNormal(){
        testReadings.add(new EnergyReading(LocalDateTime.now(), 100, "Source1"));
        testReadings.add(new EnergyReading(LocalDateTime.now(), 50, "Source2"));
        // 100 + 50 = 150 -> Average = 150/2 = 75
        calculator = new EnergyBalanceCalculator(testReadings, 100.0);

        assertEquals(75.0, calculator.getAverageProduction(), "The average of 100 and 50 must be 75.0");
    }

    // Test in case the readings list in empty
    @Test
    public void testAverageProductionWithEmptyList(){
        // Total 100 because the reading null must be ignored
        calculator = new EnergyBalanceCalculator(testReadings, 100.0);

        assertThrows(IllegalStateException.class, () -> { calculator.getAverageProduction(); });
    }

    // Test in case zero or negative readings are added
    @Test
    public void testAverageProductionWithNegativeAndZeroValues(){
        testReadings.add(new EnergyReading(LocalDateTime.now(), 0, "Source1"));
        testReadings.add(new EnergyReading(LocalDateTime.now(), -50, "Source2"));
        calculator = new EnergyBalanceCalculator(testReadings, 100.0);

        assertEquals(-25.0, calculator.getAverageProduction(), "The average of 0 and -50 must be -25.0");
    }

}
