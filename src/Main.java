import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
  // All fields are static to enable them to be used
  // within all the staic methods
  // They are all private to Enforce Encapsulation
  // They are final to enforce immutability
  private static final int ERR = 1;
  private static final int SUCCESS = 0;

  // Ansci Escape codes for coloring
  private static final String RESET = "\u001B[0m";
  private static final String RED = "\u001B[31m";
  private static final String GREEN = "\u001B[32m";
  private static final String YELLOW = "\u001B[33m";

  // We initialize a scanner object passing the standard input
  // stream as an argument opening up a constant data stream
  private static Scanner scanner = new Scanner(System.in);

  public static void main(String[] args) {
    // Game/App loop
    while (true) {

      // We begin by calling the show menu method
      showMenu();

      int choice = getNumber(scanner);
      switch (choice) {
        // NOTICE: the scanner variable holds a reference and thus
        // is passed by reference i.e only the pointer to the object
        // gets copied, making things memory efficient
        // (We only need to initialize the scanner object once)
        case 1:
          addTwoNumbers(scanner);
          break;

        case 2:
          evenOrOdd(scanner);
          break;

        case 3:
          printOneToN(scanner);
          break;

        case 4:
          displayDayOfWeek(scanner);
          break;

        case 5:
          cleanExit(scanner);
          break;

        // Catches all other numbers and input not supported by the app
        default:
          invalidInputError(scanner);
          break;
      }
    }
  }

  private static void displayDayOfWeek(Scanner scanner) {
    System.out.print("Enter a number between 1-7: ");
    int day = getNumber(scanner);

    switch (day) {
      case 1:
        System.out.println("Monday");
        break;

      case 2:
        System.out.println("Tuesday");
        break;

      case 3:
        System.out.println("Wednesday");
        break;

      case 4:
        System.out.println("Thursday");
        break;

      case 5:
        System.out.println("Friday");
        break;

      case 6:
        System.out.println("Saturday");
        break;

      case 7:
        System.out.println("Sunday");
        break;

      default:
        System.out.println("Invalid day: " + Integer.toString(day));
        break;
    }
  }

  private static void printOneToN(Scanner scanner) {
    System.out.print("Enter a number: ");
    int number = getNumber(scanner);
    for (int i = 1; i <= number; i++) {
      System.out.println(i);
    }
    System.out.println(GREEN + "Done!!" + RESET);
  }

  private static void evenOrOdd(Scanner scanner) {
    System.out.print("Enter a number: ");
    int number = getNumber(scanner);
    String result = number % 2 == 0 ? "EVEN" : "ODD";
    System.out.println(GREEN + "The Number is: " + result + RESET);
  }

  private static void addTwoNumbers(Scanner scanner) {
    // Very clean and readable :)
    System.out.print("Enter the first number: ");
    int first = getNumber(scanner);
    System.out.print("Enter the second number: ");
    int second = getNumber(scanner);
    System.out.printf(GREEN + "Result: %s \n" + RESET, first + second);
  }

  public static void showMenu() {
    // we concatenate the color escape code at the beginning to change
    // the default terminal color, then reset it at the end by
    // concatenating the RESET ansi code
    System.out.println(
        YELLOW + """


            ==== STUDENT UTILITY APP ====\n""" + RESET +
            """
                1. Add two numbers
                2. Check if a number is EVEN or ODD
                3. Print numbers from 1 to N
                4. Display day of the week
                5. Exit

                """);

    System.out.print(YELLOW + "Enter your choice: " + RESET);
  }

  // Private because this is implemnetation detail and is not
  // part of our public api
  // we don't want users/outside classes to have access to this
  private static void invalidInputError(Scanner scanner) {
    // Exits on an error and close the scanner stream
    // and sets the error code to an integer (non zero)
    // to indicate an error
    System.out.println("utility-app:  " + RED + "Please enter a valid number" + RESET);
    scanner.close();
    System.exit(ERR);
  }

  public static void cleanExit(Scanner scanner) {
    System.out.println(GREEN + "Goodbye!!");
    System.out.println("Remember to dring plenty of water" + RESET);

    // We close the canner resource to avoid a memory leak
    scanner.close();
    System.exit(SUCCESS);
  }

  // Private because this is implemnetation detail and is not
  // part of our public api
  // We don't want users/outside classes to have access to this
  private static int getNumber(Scanner scanner) {
    // it gets a number from stdin and handles any invalid
    // input error that gets thrown
    int number = 0;
    try {
      number = scanner.nextInt();
    } catch (InputMismatchException e) {
      invalidInputError(scanner);
    }
    return number;
  }
}
