# Activity: Java Logical and Ternary Operators

## Objective

Students will gain hands-on experience using Java **logical operators** (`&&`, `||`) and the **ternary operator** (`? :`) to evaluate conditions and make decisions without using `if-else` statements.

## Instructions

1. **Setup**
  - Create a package named `s04` with a subpackage named `activity` (matching `com.joysistvi.s04.activity`).
  - Inside the `activity` package, create a class named `Operator_Activity`.
  - Inside `Operator_Activity`, create a `main` method.

  > **Note:** Make sure your package name (`com.joysistvi.s04.activity`) and class name (`Operator_Activity`) match the exact spelling and casing above so CodeGo automated tests can find and run your code properly.

2. **Logical AND Operator (`&&`) — Event Entry Check**

   * Declare and initialize the following variables with sample values:

     ```java
     int age;
     boolean hasValidID;
     ```

   * Use the logical AND operator (`&&`) to evaluate whether a person is allowed to enter an event based on these conditions:

     * Age must be `18` or above.

     * Must have a valid ID (`true`).

3. **Logical OR Operator (`||`) — Class Suspension Check**

   * Declare and initialize the following variables with sample values:

     ```java
     boolean isWeekend;
     boolean isHoliday;
     ```

   * Use the logical OR operator (`||`) to determine if there are no classes today based on this condition:

     * There are no classes if it is a weekend **OR** a holiday.

4. **Ternary Operator (`? :`) — Pass or Fail Evaluation**

   * Declare and initialize the following variable with a sample value:

     ```java
     int score;
     ```

   * Use the ternary operator (`? :`) to evaluate the student's grade status based on these conditions:

     * `75` and above = `"Passed"`

     * Below `75` = `"Failed"`

5. **Ternary Operator (`? :`) — Larger Number Comparison**

   * Declare and initialize the following variables with sample values:

     ```java
     int num;
     int num2;
     ```

   * Use the ternary operator (`? :`) to determine and store the larger number between `num` and `num2`.

6. **Display the Output**

   * Print out the results of all four evaluations clearly using `System.out.println()`.

7. **Save and Run**

   * Save the file and run the program in your IDE to verify there are no syntax or runtime errors.

8. **Version Control and Submission**

   * **Git Workflow Reminder:** Before submitting, make sure your local changes are properly uploaded to your remote repository by following the standard Git process (`git add`, `git commit`, and `git push`).

   * Submit the **main GitHub repository URL** (e.g., `https://github.com/username/repository-name`) to our CodeGo.

## Sample Output

```text
=========================================
    LOGICAL & TERNARY OPERATORS ACTIVITY 
=========================================
Allowed to enter event : true
No classes today       : true
Exam Result            : Passed
Larger Number          : 45
=========================================

Process finished with exit code 0
```

## Stretch Goal (Optional Challenge)

Want to level up your console formatting? Upgrade your output into a structured **Activity Dashboard** that displays the input values alongside descriptive status messages (using extra ternary operators to convert `true`/`false` results into readable messages):

```text
==================================================
        JAVA OPERATORS ACTIVITY DASHBOARD         
==================================================

[1] EVENT ACCESS CHECK (Logical AND &&)
    Age              : 20
    Has Valid ID     : true
    Access Status    : Allowed to enter event

[2] CLASS SCHEDULE CHECK (Logical OR ||)
    Is Weekend       : false
    Is Holiday       : true
    Class Status     : No classes today

[3] EXAM EVALUATION (Ternary Operator ? :)
    Student Score    : 82
    Final Remark     : Passed

[4] NUMBER COMPARISON (Ternary Operator ? :)
    First Number     : 45
    Second Number    : 78
    Larger Number    : 78

==================================================

Process finished with exit code 0
```

> **Note:** Feel free to add comments or additional code to enhance the activity or provide explanations for certain concepts.