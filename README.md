# Data Ingestion: ISO Date Parsing (JavaBasics_Task_217_V0.1)

## 📖 Description
In many real-world scenarios, dates are received as plain text strings. This project demonstrates how to "rehydrate" such strings into rich `LocalDate` objects. By using the `parse()` method combined with the `ISO_LOCAL_DATE` formatter, we transform a static piece of text into an object capable of date arithmetic, comparison, and validation.

## 📋 Requirements Compliance
- **Input Handling**: Successfully processes the string `"2024-12-31"`.
- **Parsing Logic**: Implements the `LocalDate.parse(CharSequence, DateTimeFormatter)` method.
- **Formatter Usage**: Explicitly uses `DateTimeFormatter.ISO_LOCAL_DATE` for accuracy.
- **Variable Declaration**: Creates the `parsedLocalDate` object as requested.

## 🚀 Architectural Stack
- Java 8+ (java.time.LocalDate and java.time.format.DateTimeFormatter)

## 🏗️ Implementation Details
Parsing is the process of analyzing a string of symbols and mapping them to the fields of a specific class. In Java's Time API, if the input string does not match the expected format of the formatter, a `DateTimeParseException` is thrown, making the system robust against malformed data.

## 📋 Expected result
```text
Parsed Date Object: 2024-12-31
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Solution {

    public static void main(String[] args) {

        String inputDateString = "2024-12-31";
        LocalDate parsedLocalDate = LocalDate.parse(inputDateString, DateTimeFormatter.ISO_LOCAL_DATE);

        System.out.println("Parsed Date Object: " + parsedLocalDate);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
