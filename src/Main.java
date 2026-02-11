import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
  private static int ERR = 1;
  private static int SUCCESS = 0;

  public static void main(String[] args) {
    showMenu();
    var scanner = new Scanner(System.in);
    int choice = 0;
    try {
      choice = scanner.nextInt();
    } catch (InputMismatchException e) {
      invalidInputError();
    }
    switch (choice) {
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
        cleanExit();
        break;

      default:
        invalidInputError();
        break;
    }
  }

  private static void displayDayOfWeek(Scanner scanner) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'displayDayOfWeek'");
  }

  private static void printOneToN(Scanner scanner) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'printOneToN'");
  }

  private static void evenOrOdd(Scanner scanner) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'evenOrOdd'");
  }

  private static void addTwoNumbers(Scanner scanner) {
    System.out.println("Enter the first number: ");
    int first = 0;
    try {
      first = scanner.nextInt();
    } catch (InputMismatchException e) {
      invalidInputError();
    }

    System.out.println("Enter the second number: ");
    int second = 0;
    try {
      second = scanner.nextInt();
    } catch (InputMismatchException e) {
      invalidInputError();
    }
    System.out.printf("Result: %s \n", first + second);
  }

  public static void showMenu() {
    System.out.println("""
        ==== STUDENT UTILITY APP ====
        1. Add two numbers
        2. Check if a number is EVEN or ODD
        3. Print numbers from 1 to N
        4. Display day of the week
        5. Exit
              """);
    System.out.print("Enter your choic: ");
  }

  public static void invalidInputError() {
    System.out.println("utility-app: Please enter a valid number");
    System.exit(ERR);
  }

  public static void cleanExit() {
    System.out.println("Goodbye!!");
    System.out.println("Remember to dring plenty of water");
    System.exit(SUCCESS);
  }
}
