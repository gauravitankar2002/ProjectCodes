package Numberguessinggame;
import java.util.Random;
import java.util.Scanner;
    
     public class NumberGuessingGame{
    	 public static void main(String[] args) {
    	 Scanner scanner = new Scanner(System.in);
    	 Random random = new Random ();
    	 boolean playAgain = true;
    	 int round = 1 ;
    	 
    	 
    	 System.out.println("=== WELCOME TO THE NUMBER GUESSING GAME ===");
    	 
    	 while (playAgain) {
    		 int targetNumber = random.nextInt(100) + 1;// Generate 1 to 100
    		 int maxAttempts = 7;
    		 int attemptsUsed = 0;
    		 boolean hasWon = false;
    		 
    		 
    		 System.out.println("\n--- Round"  +  round +  " --- ");
    		 System.out.println("I have picked a number between 1 to 100.");
    	 
             System.out.println("You have"  + maxAttempts + " attempts to guess it.");
    		 
    		 while (attemptsUsed < maxAttempts) {
    		 System.out.println("\nAttempt " +(attemptsUsed + 1) + "/" + maxAttempts + " - Enter your guess:");
    			
    		     // Basic input validation to prevent crashes on non-numbers
    		 if (!scanner .hasNextInt()) {
    	     System.out.println("Invalid input! Please enter a valid number.");
    	     scanner.next ();
        	    continue;
    		    		 
    		  } 
    	 
    	     int userGuess = scanner .nextInt();
    	     attemptsUsed++;
    	     
    	     if (userGuess == targetNumber) {
    	    	 System.out.println("Correct! you guessed the number in "  + attemptsUsed + " attempt (s).");
    	    	 hasWon = true;
    	    	 break ;
    	    
    	     } else if (userGuess > targetNumber) {
    	    	 System.out.println("Too High!");
    	     } else {
    	    	 System.out.println("Too High!");
    	     }
    	 }
    	 
    	    if (!hasWon) {
    	    	System.out.println("\nYou Lost! You've reached the maximum attempts. The number was:" + targetNumber);
    	 }
    	    
    	   	  // Replay prompt
    	    System.out.print("\nDo you want to play again?(yes/no): ");
    	    String response = scanner.next().trim().toLowerCase();
    	    playAgain = response.equals("yes")|| response.equals("y");
    	    round++;
         }
        System.out.println("\nThanks for playing!");
        scanner.close();
      }
      
   }
    	        
   