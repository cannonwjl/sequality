package org.example;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CalculateTest {
    @Test
    public void testGetIndividualFee_Age10_Returns1000() {
        Calculate calculate = new Calculate();

        assertEquals(1000, calculate.getIndividualFee(10));
    }

    @Test
    public void testGetIndividualFee_Age25_Returns2000() {
        Calculate calculate = new Calculate();

        assertEquals(2000, calculate.getIndividualFee(25));
    }

    @Test
    public void testGetTotalFee_Age10Size1_Returns1000() {
        Calculate calculate = new Calculate();

        assertEquals(1000, calculate.getTotalFee(10, 1));
    }

    @Test
    public void testGetTotalFee_Age25Size1_Returns2000() {
        Calculate calculate = new Calculate();

        assertEquals(2000, calculate.getTotalFee(25, 1));
    }

    @Test
    public void testGetTotalFee_Age10Size15_Returns13500() {
        Calculate calculate = new Calculate();

        assertEquals(13500, calculate.getTotalFee(10, 15));
    }

    @Test
    public void testGetTotalFee_Age25Size15_Returns27000() {
        Calculate calculate = new Calculate();

        assertEquals(27000, calculate.getTotalFee(25, 15));
    }
}
