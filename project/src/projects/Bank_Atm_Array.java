package projects;

import java.util.Scanner;

public class Bank_Atm_Array {

	String holdername;
	double balance;
	long deposit_range;
	int pin;
	static Scanner sc = new Scanner(System.in);

	Bank_Atm_Array() {

	}

	public Bank_Atm_Array(String holdername, double balance, long deposit_range, int pin) {
		super();
		this.holdername = holdername;
		this.balance = balance;
		this.deposit_range = deposit_range;
		this.pin = pin;
	}

	public static void main(String[] args) {

		System.out.println("**Welcome to the ATM**");

		Bank_Atm_Array B = new Bank_Atm_Array("Keerthi", 5000.00, 10000, 2000);
		Bank_Atm_Array B1 = new Bank_Atm_Array("Praveen", 12000.00, 10000, 2500);
		Bank_Atm_Array B2 = new Bank_Atm_Array("Anusha", 5200, 10000, 2100);
		Bank_Atm_Array B3 = new Bank_Atm_Array("Manasa", 500, 10000, 200);
		Bank_Atm_Array B4 = new Bank_Atm_Array("Meghana", 7000, 10000, 20);

		 Bank_Atm_Array[] arr = { B, B1, B2, B3, B4 };

		System.out.println("enter the pin");
		int pins = sc.nextInt();

		for (Bank_Atm_Array a : arr) {

			if (pins == a.pin) {
				System.out.println("your pin has matched " + a.holdername);
				System.out.println("enter u r choice ");
				System.out.print("1. check balance  2. deposit");
				int choice = sc.nextInt();

				switch (choice) {
				case 1:
					System.out.println("your balance is : " + a.balance);
					break;

				case 2:
					System.out.println("enter amount to depost: ");
					long deposit = sc.nextInt();
					if (deposit <= a.deposit_range) {
						System.out.println("your amount is deposited succesfully");
					} else {
						System.out.println("invalid amount to deposit");
					}
				}

			}
//			else {
//				System.out.println("invalid pin");
//							break;
//			 }

		}

	}

}
