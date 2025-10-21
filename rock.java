import java.util.Scanner;
import java.util.Random;
class rock {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       Random random = new Random();
       
        // Declare variables
        String rock = "rock";
        String scissors = "scissors";
        String paper = "paper";

        String[] choices = {rock, paper, scissors};
        String playerChoice;
        String compChoice;
        String playAgain = "yes";

        System.out.println("***********************************");
        System.out.println("Welcome to Rock, Paper, & Scissors!");
        System.out.println("***********************************");


        do{
        // get choice from user
        System.out.print("Enter your move (rock, paper, scissors): ");
        playerChoice = scanner.nextLine().toLowerCase();


        if(!playerChoice.equals("rock") && 
                !playerChoice.equals("paper") &&
                !playerChoice.equals("scissors")) {
            System.out.println("Invalid choice!");
            continue;

        }
        // get random choice for the computer
        compChoice = choices[random.nextInt(3)];
        System.out.println("Computer choice: " + compChoice);

        

        
        
        // check win conditions
        if(playerChoice.equals(compChoice)){
            System.out.println("*************");
            System.out.println("It is a tie!");
        } else if(playerChoice.equals("rock") && compChoice.equals("scissors")){
            System.out.println("*************");
            System.out.println("You win!");
        } else if(playerChoice.equals("scissors") && compChoice.equals("paper")){
            System.out.println("*************");
            System.out.println("You win!");
        } else if(playerChoice.equals("paper") && compChoice.equals("rock")){
            System.out.println("*************");
            System.out.println("You win!");
        } else {
            System.out.println("*************");
            System.out.println("You lose!");
        }

        //ask to play again
        
        System.out.println("**************************************");
        System.out.print("Would you like to play again? (yes/no): ");
        playAgain = scanner.nextLine().toLowerCase();
        System.out.println("**************************************");

        

        } while(playAgain.equals("yes"));

        // Goodbye Message
        System.out.println("GoodBye!");

       scanner.close();
        }
}