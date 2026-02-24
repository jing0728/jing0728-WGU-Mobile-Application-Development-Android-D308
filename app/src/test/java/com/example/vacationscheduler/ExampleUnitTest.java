package com.example.vacationscheduler;

import com.example.vacationscheduler.utils.DateUtils;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * This test class verifies the DateUtils validation logic for the Vacation Scheduler app.
 * These tests ensure that date validation, date range checking, and business rules
 * work correctly without requiring an Android device or emulator.
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
public class ExampleUnitTest {

    /**
     * Test Case 1: Valid Date Format
     * Verifies that properly formatted dates (MM/dd/yyyy) are recognized as valid.
     */
    @Test
    public void testValidDateFormat() {
        String validDate = "12/25/2024";
        boolean result = DateUtils.isValidDate(validDate);
        assertTrue("Expected valid date '12/25/2024' to be recognized as valid", result);
    }

    /**
     * Test Case 2: Invalid Date Format
     * Verifies that dates in wrong format (e.g., ISO format) are rejected.
     */
    @Test
    public void testInvalidDateFormat() {
        String invalidFormatDate = "2024-12-25";
        boolean result = DateUtils.isValidDate(invalidFormatDate);
        assertFalse("Expected date in wrong format '2024-12-25' to be rejected", result);
    }

    /**
     * Test Case 3: Null Date Handling
     * Verifies that null inputs are handled gracefully without crashes.
     */
    @Test
    public void testNullDate() {
        String nullDate = null;
        boolean result = DateUtils.isValidDate(nullDate);
        assertFalse("Expected null date to be rejected", result);
    }

    /**
     * Test Case 4: Empty String Handling
     * Verifies that empty strings are rejected as invalid dates.
     */
    @Test
    public void testEmptyDate() {
        String emptyDate = "";
        boolean result = DateUtils.isValidDate(emptyDate);
        assertFalse("Expected empty date string to be rejected", result);
    }

    /**
     * Test Case 5: Impossible Date Values
     * Verifies that logically impossible dates (like Feb 30th) are rejected.
     */
    @Test
    public void testInvalidDateValues() {
        String impossibleDate = "02/30/2024";
        boolean result = DateUtils.isValidDate(impossibleDate);
        assertFalse("Expected impossible date '02/30/2024' to be rejected", result);
    }

    /**
     * Test Case 6: Valid Date Range
     * Verifies that vacation date ranges with end date after start date are valid.
     */
    @Test
    public void testValidDateRange() {
        String startDate = "01/01/2024";
        String endDate = "01/10/2024";
        boolean result = DateUtils.isEndDateAfterStartDate(startDate, endDate);
        assertTrue("Expected end date after start date to be valid", result);
    }

    /**
     * Test Case 7: Invalid Date Range (End Before Start)
     * Verifies that backwards date ranges are rejected.
     */
    @Test
    public void testEndDateBeforeStartDate() {
        String startDate = "01/10/2024";
        String endDate = "01/01/2024";
        boolean result = DateUtils.isEndDateAfterStartDate(startDate, endDate);
        assertFalse("Expected end date before start date to be invalid", result);
    }

    /**
     * Test Case 8: Single-Day Vacation
     * Verifies that vacations with same start and end date are allowed.
     */
    @Test
    public void testSameStartAndEndDate() {
        String startDate = "01/15/2024";
        String endDate = "01/15/2024";
        boolean result = DateUtils.isEndDateAfterStartDate(startDate, endDate);
        assertTrue("Expected same start and end date to be valid (single-day vacation)", result);
    }

    /**
     * Test Case 9: Excursion Within Vacation Range
     * Verifies that excursions scheduled during vacation dates are valid.
     */
    @Test
    public void testExcursionDateInRange() {
        String excursionDate = "01/05/2024";
        String vacationStartDate = "01/01/2024";
        String vacationEndDate = "01/10/2024";
        boolean result = DateUtils.isDateInRange(excursionDate, vacationStartDate, vacationEndDate);
        assertTrue("Expected excursion date within vacation range to be valid", result);
    }

    /**
     * Test Case 10: Excursion Outside Vacation Range
     * Verifies that excursions outside vacation dates are rejected.
     */
    @Test
    public void testExcursionDateOutOfRange() {
        String excursionDate = "01/15/2024";
        String vacationStartDate = "01/01/2024";
        String vacationEndDate = "01/10/2024";
        boolean result = DateUtils.isDateInRange(excursionDate, vacationStartDate, vacationEndDate);
        assertFalse("Expected excursion date outside vacation range to be invalid", result);
    }

    /**
     * Test Case 11: Excursion on Vacation Start Date
     * Verifies boundary condition: excursions can be on the first day of vacation.
     */
    @Test
    public void testExcursionOnStartDate() {
        String excursionDate = "01/01/2024";
        String vacationStartDate = "01/01/2024";
        String vacationEndDate = "01/10/2024";
        boolean result = DateUtils.isDateInRange(excursionDate, vacationStartDate, vacationEndDate);
        assertTrue("Expected excursion on vacation start date to be valid", result);
    }

    /**
     * Test Case 12: Excursion on Vacation End Date
     * Verifies boundary condition: excursions can be on the last day of vacation.
     */
    @Test
    public void testExcursionOnEndDate() {
        String excursionDate = "01/10/2024";
        String vacationStartDate = "01/01/2024";
        String vacationEndDate = "01/10/2024";
        boolean result = DateUtils.isDateInRange(excursionDate, vacationStartDate, vacationEndDate);
        assertTrue("Expected excursion on vacation end date to be valid", result);
    }

    /**
     * Test Case 13: Date Formatting
     * Verifies that the formatDate utility function works correctly.
     */
    @Test
    public void testDateFormatting() {
        String inputDate = "01/15/2024";
        String result = DateUtils.formatDate(inputDate);
        assertEquals("Expected formatted date to match input for valid date", inputDate, result);
    }

    /**
     * Test Case 14: Whitespace Handling
     * Verifies that dates with leading/trailing whitespace are handled correctly.
     */
    @Test
    public void testDateWithWhitespace() {
        String dateWithSpaces = "  01/15/2024  ";
        boolean result = DateUtils.isValidDate(dateWithSpaces);
        assertTrue("Expected date with whitespace to be valid after trimming", result);
    }
}