# Activity: Load Registration Simulator (Methods and Loops)

## Overview

Create a terminal-based Java program that simulates a USSD menu for browsing and subscribing to mobile data promos.

This activity practices **methods, loops, switch statements, user input, exception handling, and program flow**.

## Setup

1. Create a Java file named `LoadRegistrationCLI.java`.
2. Put it in the package `com.joysistvi.s12.discussion`.
3. Create a public class named `LoadRegistrationCLI`.
4. Add a `main` method.
5. Import `Scanner` and create one shared class-level `Scanner` so all methods can read from the same terminal input.

```java
package com.joysistvi.s12.discussion;

import java.util.Scanner;

public class LoadRegistrationCLI {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Start the program here.
    }
}
```

Make sure the package name, class name, and filename match these instructions.

## Program Flow

The program should follow this order:

1. Ask the user to enter the USSD code `*143#`.
2. If the code is incorrect, display an error message and stop the current run.
3. If the code is correct, display the main menu.
4. Let the user select a promo category, then a promo.
5. Display the selected promo's details and let the user subscribe or exit.
6. Keep the main menu and promo menus running while the user navigates them.
7. End the program when the user subscribes, chooses Exit in the promo details menu, or chooses Exit from the main menu.

Use loops to keep the menus available. Do not create an exit-confirmation method or ask the user to confirm exiting. Use a boolean variable or another appropriate way to stop the menu loops when the user chooses an ending action.

## Required Methods

Split the program into methods with these names and responsibilities:

1. **`main(String[] args)`** — starts the program by calling `dialUssdCode()`.
2. **`dialUssdCode()`** — displays the USSD instruction, reads the code, and calls `promptMainMenu()` only when the code is correct.
3. **`promptMainMenu()`** — uses a loop to display the main menu until the user subscribes or exits. Use a `switch` statement to call the selected category method.
4. **`goPlusPromo()`** — displays the Go+ promo list and handles the user's selection.
5. **`goPromo()`** — displays the Go promo list and handles the user's selection.
6. **`goExtraPromo()`** — displays the GoEXTRA promo list and handles the user's selection.
7. **`unli5GPromo()`** — displays the UNLI 5G promo list and handles the user's selection.
8. **`allNetPromo()`** — displays the ALLNET promo list and handles the user's selection.
9. **`promoDetailsMenu(...)`** — displays the selected promo's details and handles Subscribe or Exit.
10. **`getInput(String prompt)`** — repeatedly prompts until the user enters a valid integer.
11. **`clearScreen()`** — clears the terminal before displaying a new menu.

Do not create or use an `exitMethod()`.

## Numeric Input Helper

Use the shared class-level `scanner` in this method. It keeps asking until the user enters an integer and prevents invalid text input from crashing the program.

```java
// Keeps asking until the user enters a valid integer
public static int getInput(String prompt) {
    while (true) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
    }
}
```

Use `getInput()` for every numeric choice: the main menu, each promo menu, and the Subscribe/Exit menu. Do not mix `scanner.nextInt()` with `scanner.nextLine()`.

After getting an integer, check whether it is a valid choice for the current menu. If it is unavailable, show an error message and ask again. Invalid text and unavailable choices must not crash or unexpectedly terminate the program.

## Clear the Terminal

Call `clearScreen()` before displaying a new menu to keep the terminal organized.

```java
// Clears the terminal using ANSI escape codes
public static void clearScreen() {
    System.out.print("\033[H\033[2J");
    System.out.flush();
}
```

Some terminals may not support ANSI escape codes. The program should still work if the terminal does not clear.

## Menu Requirements

### USSD Code

Display:

```text
Dial *143# to access Globe Services
Enter USSD Code:
```

Accept only `*143#`. If the user enters another code, display an error message and stop the current run before showing the menus.

### Main Menu

Display:

```text
        * Load Registration *
    [1] Go+
    [2] Go
    [3] GoEXTRA
    [4] UNLI 5G
    [5] ALLNET
    [0] Exit
Enter a choice:
```

Choices `1` through `5` open the matching promo menu. Choice `0` ends the program immediately without a confirmation prompt. An invalid choice should display an error and allow the user to try again.

### Promo Menus

Each category must have its own method and display the following options:

```text
*** Go+ Promos ***
[1] Go+99
[2] Go+129
[3] Go+149
[4] Back
[0] Exit
```

```text
*** Go Promos ***
[1] Go50
[2] Go90
[3] Go120
[4] Back
[0] Exit
```

```text
*** GoEXTRA Promos ***
[1] GoEXTRA99
[2] GoEXTRA129
[3] GoEXTRA149
[4] Back
[0] Exit
```

```text
*** UNLI 5G Promos ***
[1] UNLI 5G 99
[2] UNLI 5G 149
[3] UNLI 5G 199
[4] Back
[0] Exit
```

```text
*** ALLNET Promos ***
[1] ALLNET99
[2] ALLNET149
[3] ALLNET199
[4] Back
[0] Exit
```

Choice `4` returns to the main menu. Choice `0` ends the program immediately. Choices `1` through `3` open the selected promo details. An invalid choice should display an error and allow the user to try again.

### Promo Details and Actions

Display the selected promo name, a one-line description, and these choices:

```text
*** Go+99 Promo ***
-> Get 8 GB for all sites + 8GB
[1] Subscribe
[2] Exit
Enter a choice:
```

Use the promo information provided by your instructor for each promo. Do not invent data inclusions.

- Choice `1` displays `You are now subscribed to <promo name>` and ends the program.
- Choice `2` ends the program immediately.
- Any other choice displays an error and asks again.

## Sample Run

```text
Dial *143# to access Globe Services
Enter USSD Code: *143#

        * Load Registration *
    [1] Go+
    [2] Go
    [3] GoEXTRA
    [4] UNLI 5G
    [5] ALLNET
    [0] Exit
Enter a choice: 1

        *** Go+ Promos ***
    [1] Go+99
    [2] Go+129
    [3] Go+149
    [4] Back
    [0] Exit
Enter a choice: 1

        *** Go+99 Promo ***
-> Get 8 GB for all sites + 8GB
    [1] Subscribe
    [2] Exit
Enter a choice: 1

You are now subscribed to Go+99
```

## Save, Run, and Submit

1. Run the program in your IDE and try valid and invalid inputs.
2. Confirm that invalid numeric input and unavailable menu choices do not crash the program.
3. Push your work to GitHub using `git add`, `git commit`, and `git push`.
4. Submit the main GitHub repository URL in CodeGo.

This activity will be manually checked by your instructor. Be ready to explain how your methods, `switch` statements, input-validation loop, and menu loops work.
