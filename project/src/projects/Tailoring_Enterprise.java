package projects;

import java.util.Scanner;

class Dresses extends Botique {

	Scanner sc = new Scanner(System.in);

	void calculate_Price() {

		System.out.println("Enter the number of dresses :");
		int count = sc.nextInt();
		// sc.nextLine();
		System.out.println("Enter its yours/not");
		String choice = sc.next();
		System.out.println("In how many days u want :- ");
		int days = sc.nextInt();

		if (choice == "there" && days >= 7) {

			int Amount = count * 300;
			System.out.println(Amount);

		} else if (choice == "there" && days <= 7) {

			int Amount = count * 350;
			System.out.println(Amount);
		} else if (choice == "yours" && days >= 7) {
			int Amount = count * 350;
			System.out.println(Amount);
		}

		else {
			int Amount = count * 400;
			System.out.println(Amount);
		}

	}

	@Override
	void display() {

	}

}

class Normal_Blouse extends Botique {

	Scanner sc = new Scanner(System.in);

	void calculate_Price() {

		System.out.println("enter how many blouses :-");
		int count = sc.nextInt();

		System.out.println("In how many days u want :- ");
		int days = sc.nextInt();

		System.out.println("Enter its yours/not");
		String choice = sc.next();

		switch (choice) {

		case "there": {
			if (days >= 7) {
				int Amount = count * 300;
				System.out.println(Amount);
			} else {
				int Amount = count * 350;
				System.out.println(Amount);
			}
		}

		case "yours": {
			if (days >= 7) {
				int Amount = count * 350;
				System.out.println(Amount);
			} else {
				int Amount = count * 400;
				System.out.println(Amount);
			}
		}

		}

	}

}

class Design_Blouse extends Botique {

}

public class Tailoring_Enterprise {

	void main() {

		System.out.println("Welcome to tailoring enterprise");
		System.out.println();

//		Dresses D = new Dresses();
//		D.calculate_Price();

		Normal_Blouse B = new Normal_Blouse();
		B.calculate_Price();

	}

}
