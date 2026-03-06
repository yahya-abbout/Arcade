import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("***Welcome to MR robot Arcade***\n");

        while (true) {
            System.out.println("what do you want to play?");
            System.out.println("1.Rock,Paper,Scissors");
            System.out.println("2.Palindrom game");
            System.out.println("3.Number Guessing");
            // break at number 4
            System.out.println("4.Exit");

            if (!scanner.hasNextInt()) {
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                String[] options = {"rock", "paper", "scissors"};
                String playAgain = "";

                do {
                    System.out.print("enter your choice (rock,paper,scissors): ");
                    String player = scanner.nextLine().toLowerCase();

                    if (!player.equals("rock") && !player.equals("paper") && !player.equals("scissors")) {
                        continue;
                    }

                    String computer = options[random.nextInt(3)];
                    System.out.println("computer chose: " + computer);

                    if (player.equals(computer)) {
                        System.out.println("it's a tie!");
                    } else if (
                            player.equals("paper") && computer.equals("rock") ||
                                    player.equals("scissors") && computer.equals("paper") ||
                                    player.equals("rock") && computer.equals("scissors")
                    ) {
                        System.out.println("you won!");
                    } else {
                        System.out.println("you lost!");
                    }

                    System.out.println("Play again(yes/no)");
                    playAgain = scanner.nextLine();
                } while (playAgain.equalsIgnoreCase("yes"));
            }

            else if (choice == 2) {
                String playAgain;

                do {
                    System.out.println("enter a palindrome word");
                    String word = scanner.nextLine();
                    String reversed = new StringBuilder(word).reverse().toString();

                    if (word.equals(reversed)) {
                        System.out.println("palindrome word");
                    } else {
                        System.out.println("not palindrome");
                    }

                    System.out.println("Play again(yes/no)");
                    playAgain = scanner.nextLine();
                } while (playAgain.equalsIgnoreCase("yes"));
            }

            else if (choice == 3) {
                String playAgain;

                do {
                    int randomNumber = random.nextInt(10) + 1;
                    System.out.println("Guess a number between 1 and 10");

                    int guess = scanner.nextInt();
                    scanner.nextLine();

                    while (guess != randomNumber) {
                        System.out.println("enter a number");
                        guess = scanner.nextInt();
                        scanner.nextLine();
                    }

                    System.out.println("you guessed the number correct: " + randomNumber);
                    System.out.println("Play again(yes/no)");
                    playAgain = scanner.nextLine();
                } while (playAgain.equalsIgnoreCase("yes"));
            }

            else if (choice == 4) {
                break;
            }
        }
    }
}
