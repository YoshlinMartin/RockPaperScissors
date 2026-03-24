import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner= new Scanner(System.in);
        Random random = new Random();

        //declaring variables
        String[] choices ={"rock", "paper", "scissors"};
        String playerChoice;
        String computerChoice;
        String playAgain = "yes";

        do {
            System.out.print("Enter your move (rock, paper, scissors): ");
            playerChoice =scanner.nextLine().toLowerCase();

            //stating which choices the user can select
            if(!playerChoice.equals("rock") &&
                    !playerChoice.equals("paper") &&
                    !playerChoice.equals("scissors")){
                System.out.println("Invalid choice");
                continue;
            }

            //computer randomly selects code
            computerChoice = choices[random.nextInt(3)];
            System.out.println("Computer choice: " + computerChoice);

            //condition if it's a tie
            if(playerChoice.equals(computerChoice)){
                System.out.println("It's a tie");
            }
            //conditions if the user wins
            else if((playerChoice.equals("rock") && computerChoice.equals("scissors")) ||
                    (playerChoice.equals("paper") && computerChoice.equals("rock")) ||
                    playerChoice.equals("scissors") && computerChoice.equals("paper")){
                System.out.println("You win!");
            }
            //if it doesn't fall within those parameters, then lose
            else{
                System.out.println("You lose!");
            }

            //enter if user wants to play again.
            System.out.print("Play again (yes/no): ");
            playAgain = scanner.nextLine().toLowerCase();

        //repeat is yes
        }while(playAgain.equals("yes"));

        System.out.println("Thanks for playing!");
        scanner.close();
    }
}