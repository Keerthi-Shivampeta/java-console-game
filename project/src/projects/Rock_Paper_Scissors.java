package projects;

import java.util.Random;
import java.util.Scanner;

public class Rock_Paper_Scissors {

	void main() {
		Scanner sc = new Scanner(System.in);  // for the user input
		Random r = new Random(); // to get a random choice

		
		// initializing 
		
		String[] choices = { "rock", "paper", "scissor"}; //array of string with the choices 
		String players_choice; // player
		String computer_choice; // computer 

		String playagain = "yes"; // this is for asking and initially it is kept yes later it will be choosed according to the requirement

		
		// to run a loop for playing the game.
		
		do {
			System.out.print("Enter u r move (rock,paper,scissor) : "); // enter the choice 
			players_choice = sc.nextLine().toLowerCase(); // it can accept both upper case and lower case letters

			// condition if the player does not choose any of the choice ,it shows invalid 
			if (!players_choice.equals("rock") && !players_choice.equals("paper")
					&& !players_choice.equals("scissor")) {
				System.out.println("Invalid choice ..please choose any of the options asked ");
				continue;
			}

			// this is for knowing the computers choice which computer chooses randomly 
			computer_choice = choices[r.nextInt(3)];
			System.out.println("Computer Choice : " + computer_choice);
			
			// from here the conditions apply 

			if (players_choice.equals(computer_choice)) { // it the choices of both are same 
				System.out.println("It's a tie");
			}

			// if the choice is either one the the user wins 
			
			else if (players_choice.equals("rock") && computer_choice.equals("scissor")) {
				System.out.println("You won :))");
			}

			else if (players_choice.equals("scissor") && computer_choice.equals("paper")) {
				System.out.println("You won :)) ");

			}

			else if (players_choice.equals("paper") && computer_choice.equals("rock")) {
				System.err.println("You won :)) ");

			}

			// if the choice is not from the above u lost the game 
			else {
				System.err.println("You lost :(");

			}

			// asks do u want repeat..?
			System.out.println("Do u want to play again..?");
			playagain = sc.nextLine(); // enter the answer here 

		} while (playagain.equals("yes")); // when u say yes again the code goes back to the do start point.
		

		System.err.println("Thanks for playing :) "); // if user says no this gets displayed.

		sc.close();

	}

}
