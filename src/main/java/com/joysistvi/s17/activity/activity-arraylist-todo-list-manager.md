# Activity: Conditional To-Do List Manager (ArrayList)

## Objective

Practice using an ArrayList, methods, loops, and conditional statements by creating a console-based to-do list manager.

## Setup

1. In your IDE, create package `com.joysistvi.s17.activity`.
2. Create a public class named `TodoManager` in `TodoManager.java`.
3. Add the `main()` method to `TodoManager`.
4. Your project should contain:

    ```text
    src/main/java/com/joysistvi/s17/activity/TodoManager.java
    ```

> Match the package and class names exactly so CodeGo can find your program.

## Instructions

### 1. Declare the Scanner and Task List

Import `java.util.Scanner` and `java.util.ArrayList`. Inside the class, outside `main()`, declare these static fields:

```java
static Scanner scanner = new Scanner(System.in);
static ArrayList<String> tasks = new ArrayList<>();
```

### 2. Create the Input Helper

Add this method. Use it whenever the program asks for a menu or task number:

```java
public static int getInput(String prompt) {
    while (true) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid Input. Please enter a number.");
        }
    }
}
```

If the user enters text that is not an integer, show the error and ask again. The program should keep running.

### 3. Create the Menu

Create `showMenu()` to display:

```text
--- Todo Manager Menu ---
1. Add a task
2. View all tasks
3. Update a task
4. Remove a task
5. Clear all tasks
0. Exit
```

In `main()`, ask for the menu choice with `getInput("Enter your choice: ")`.

### 4. Create the Task Methods

Create these public static methods:

- `addTask()`: prompt for a task using `scanner.nextLine()` and add it to `tasks`.
- `viewTasks()`: display each task with a number starting at 1. If the list is empty, display `No tasks yet.`.
- `updateTask()`: ask for a task number with `getInput()`. If it exists, ask for replacement text and update it. Otherwise, display `Invalid task number.`.
- `removeTask()`: ask for a task number with `getInput()` and remove it. If the number does not exist, display `Invalid task number.`.
- `clearTasks()`: remove all tasks from the list.

Task numbers shown to the user start at 1. Convert a valid task number to its corresponding ArrayList index. If update or remove is selected while the list is empty, display `No tasks yet.`.

You may add short confirmation messages after adding, updating, removing, or clearing a task.

### 5. Use Conditions and Keep the Menu Running

In `main()`, use a switch statement or an if-else ladder to handle each menu choice:

- `1` calls `addTask()`.
- `2` calls `viewTasks()`.
- `3` calls `updateTask()`.
- `4` calls `removeTask()`.
- `5` calls `clearTasks()`.
- `0` displays `Exiting TodoManager. Goodbye!` and ends the program.
- Any other number displays `Invalid choice. Please try again.` and shows the menu again.

Use a loop so the menu continues until the user selects `0`. Do not use `System.exit()` to stop the program.

## Sample Run

```text
--- Todo Manager Menu ---
1. Add a task
2. View all tasks
3. Update a task
4. Remove a task
5. Clear all tasks
0. Exit
Enter your choice: 1
Enter task: Review Java methods
Task added.

--- Todo Manager Menu ---
1. Add a task
2. View all tasks
3. Update a task
4. Remove a task
5. Clear all tasks
0. Exit
Enter your choice: 2
1. Review Java methods

--- Todo Manager Menu ---
1. Add a task
2. View all tasks
3. Update a task
4. Remove a task
5. Clear all tasks
0. Exit
Enter your choice: 0
Exiting TodoManager. Goodbye!
```

## Save, Run, and Submit

1. Save `TodoManager.java` in the package shown in Setup.
2. Test adding, viewing, updating, removing, and clearing tasks.
3. Test nonnumeric menu input, an invalid task number, and viewing an empty list.
4. Submit your main GitHub repository URL as instructed by your trainer.

The checker focuses on the list behavior and required messages. Menu spacing and extra confirmation messages may vary.
