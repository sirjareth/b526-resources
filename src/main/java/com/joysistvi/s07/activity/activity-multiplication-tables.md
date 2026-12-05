# Activity: Multiplication Tables using Java (Looping)

## Overview

Create two separate Java console programs that display multiplication tables. The first program uses `Scanner` to print one table chosen by the user. The second program uses nested `for` loops to print tables 1 through 10.

## Required package and class names

Create both classes in the package `com.joysistvi.s07.activity`:

1. `MultiplicationTableScanner_Activity.java` containing the public class `MultiplicationTableScanner_Activity`.
2. `MultiplicationTablesNested_Activity.java` containing the public class `MultiplicationTablesNested_Activity`.

Each class must have its own `main` method. Keep the two programs in separate `.java` files.

## Part 1: One multiplication table using Scanner

In `MultiplicationTableScanner_Activity`:

- Use `Scanner` to ask the user which multiplication table to display.
- Read the user's integer choice. The CodeGo checker will provide `5` as the input.
- Display only the selected table, from multiplier 1 through 10.
- Clearly label the selected table, for example: `Multiplication Table of 5`.

Example rows:

```text
5 x 1 = 5
5 x 2 = 10
...
5 x 10 = 50
```

## Part 2: Tables 1 through 10 using nested for loops

In `MultiplicationTablesNested_Activity`:

- Use an outer `for` loop for table numbers 1 through 10.
- Inside it, use an inner `for` loop for multipliers 1 through 10.
- Clearly label each table, for example: `Multiplication Table of 2`.
- Print every multiplication row from multiplier 1 through 10 for each table.

For example, the table for 2 includes:

```text
Multiplication Table of 2
2 x 1 = 2
2 x 2 = 4
2 x 3 = 6
2 x 4 = 8
2 x 5 = 10
2 x 6 = 12
2 x 7 = 14
2 x 8 = 16
2 x 9 = 18
2 x 10 = 20
```

## Output format

Write each multiplication row in this format, with the correct product:

```text
<number> x <multiplier> = <product>
```

Spacing around the symbols may vary. The automatic checker verifies the selected table in Part 1 and the complete set of tables and products in Part 2. It checks the displayed behavior; the requirement to use nested `for` loops in Part 2 remains a code-structure requirement.

## Save, run, and submit

1. Save both files and run each program in your IDE.
2. Push your code to GitHub using `git add`, `git commit`, and `git push`.
3. Submit the URL of your main GitHub repository in Google Classroom.
