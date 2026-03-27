package random_number_game;

import java.util.Random;
import java.util.Scanner;

public class Guess_the_random_num {

	void main() {

		String s = "";
		boolean status = false;//initially the status is assumed as false

		do {
			Scanner sc = new Scanner(System.in);//used for taking the user input 
			int n = 0;
			sc.close();
			Random r = new Random();//object creation 
			int random_number = r.nextInt(10) + 1;
			int attempts = 3; // u have only 3 attempts 
			for (int i = 1; i <=attempts; i++) {
				System.out.println("Enter a number between 1-10");
				n = sc.nextInt();//user enters the number between 1-10
				if (random_number == n) {   // if the num u entered and the random number is same ,it gives the below statement 
					System.out.println("Hurray..!You won the game :)");
					status = true;// the status becomes true after printing the status 
					break;  
				} else if (n > random_number) {  // if the number  is above the random number 
					System.out.println("Too high! Try again.");
				} else {  // if the number is below the random number 
					System.out.println("Too low! Try again.");
				}

				System.out.println("Attempts left: " + (attempts - i));// calculates the attempts left 

			}
			if (!status) {  // if u miss the 3 attempts ,then the statement below gets printed.
				System.err.println("OOPS..! You loss the game :(");
			}
			System.out.println("Do you want to play again..?");//asks u want to play 
			s = sc.next(); // if u say yes --> the above code runs again.
		
		} while (s.equalsIgnoreCase("Yes"));
		System.out.println("Thanks for playing..");  // if u say no it gives this statement.
	}

}
