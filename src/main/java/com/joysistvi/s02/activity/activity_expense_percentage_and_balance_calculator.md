# Activity: Expense Percentage and Balance Calculator

## Objective

Students will gain hands-on experience performing arithmetic operations with Java **variables** and formatting numeric outputs using `System.out.printf()`.

## Instructions

1. **Setup**
   - Create a Java file and name it `ExpenseCalculator_Activity.java`.
   - Inside the file, create a `public class` named `ExpenseCalculator_Activity` matching your filename and include the `main` method.

2. **Declare and Initialize Given Variables**
   - Inside the `main` method, declare and initialize the following `double` variables with their exact given values:

     ```java
     double income = 50000;
     double foodAllowance = 15000;
     double transportation = 2500;
     double rent = 4500;
     double utilityBill = 3500;
     ```

3. **Calculate Expense Percentages**
   - Compute the percentage of each expense relative to the total `income` using the formula:

     $$
     \text{Percentage} = \left(\frac{\text{Expense}}{\text{Income}}\right) \times 100
     $$

4. **Calculate Remaining Balance**
   - Compute the total expenses and deduct the sum from the total `income` to get the remaining balance.

5. **Format and Display the Output**
   - Present the calculated result for each expense in percentage form alongside the remaining balance.
   - Apply Java's `System.out.printf()` method to round off and format your percentage outputs cleanly (e.g., `30.0%` instead of long decimal places).

6. **Save and Run**
   - Save the file and run the program in your IDE to verify there are no syntax or runtime errors.

7. **Version Control and Submission**
   - **Git Workflow Reminder:** Before submitting, make sure your local changes are properly uploaded to your remote repository by following the standard Git process (`git add`, `git commit`, and `git push`).
   - Submit the **main GitHub repository URL** (e.g., `https://github.com/username/repository-name`) to our Google Classroom.

## Sample Output

```text
=========================================
      MONTHLY EXPENSE BREAKDOWN          
=========================================
Total Income      : 50000.00
-----------------------------------------
Food Allowance    : 30.0%
Transportation    : 5.0%
Rent              : 9.0%
Utility Bill      : 7.0%
-----------------------------------------
Remaining Balance : 24500.00
=========================================

Process finished with exit code 0
```

> **Note:** Feel free to add comments or additional code to enhance the activity or provide explanations for certain concepts.