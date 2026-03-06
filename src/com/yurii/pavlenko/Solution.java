package com.yurii.pavlenko;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Data ingestion utility.
 * Description: Converts a raw date string into a LocalDate object using standard ISO formatting.
 */
public class Solution {

    public static void main(String[] args) {
        // Raw date string in ISO format (year-month-day)
        String inputDateString = "2024-12-31";

        // Parse the string into a LocalDate object using the standard ISO formatter
        // We explicitly specify the formatter to ensure strict compliance with ISO_LOCAL_DATE
        LocalDate parsedLocalDate = LocalDate.parse(inputDateString, DateTimeFormatter.ISO_LOCAL_DATE);

        // Display the obtained date object to confirm successful conversion
        System.out.println("Parsed Date Object: " + parsedLocalDate);
    }
}