# Activity: Age Categorizer ⚡

## Objective

Students will gain hands-on experience using Java **conditional statements** (`if-else-if` ladder) and input validation logic to classify numeric values into specific age categories.

## Instructions

1. **Setup**
   * In your IDE, create a package named `s05` with a subpackage named `activity` (matching `com.joysistvi.s05.activity`).
  - Inside the `activity` package, create a class named `AgeCategorizer_Activity`.
  - Inside `AgeCategorizer_Activity`, create a `main` method.

   > **Note:** Make sure your package name (`com.joysistvi.s05.activity`) and class name (`AgeCategorizer_Activity`) match the exact spelling and casing above so CodeGo automated tests can find and run your code properly.

2. **Declare and Initialize Variable**
   * Inside the `main` method, declare and initialize an `int age` variable directly in your code with a sample value (e.g., `int age = 24;`).

3. **Validate the Age**
   * Before categorizing, check if the `age` falls within the valid range of `0` to `100` (inclusive).
   * If the `age` is outside the valid range (less than `0` or greater than `100`), display `"Invalid Age"` and terminate the program immediately (e.g., using `return;` or structuring your `if-else` block accordingly).

4. **Categorize Age Using an `if-else-if` Ladder**
   * If the age is valid, determine its corresponding category based on the table below:

     | Age Range | Category |
     | :--- | :--- |
     | `0 - 2` | Baby |
     | `3 - 12` | Child |
     | `13 - 19` | Teenager |
     | `20 - 29` | Young Adult |
     | `30 - 59` | Adult |
     | `60 - 100` | Senior |

5. **Display the Output**
   * Print out the given `age` and its corresponding category clearly using `System.out.println()`.

6. **Save and Run**
   * Save your work and run the program in your IDE to verify there are no syntax or runtime errors. Test your program with different age values (including invalid ones like `-5` or `105`) to ensure all branches work properly.

7. **Version Control and Submission**
   * **Git Workflow Reminder:** Before submitting, make sure your local changes are properly uploaded to your remote repository by following the standard Git process (`git add`, `git commit`, and `git push`).
   * Submit the **main GitHub repository URL** (e.g., `https://github.com/username/repository-name`) to our CodeGo.

## Sample Output

### Valid Age Example
```
=========================================
        AGE CATEGORIZER ACTIVITY         
=========================================
Age      : 24
Category : Young Adult
=========================================

Process finished with exit code 0
```

### Invalid Age Example
```
=========================================
        AGE CATEGORIZER ACTIVITY         
=========================================
Invalid Age
=========================================

Process finished with exit code 0
```

> **Note:** Feel free to add comments or additional code to enhance the activity or provide explanations for certain concepts.