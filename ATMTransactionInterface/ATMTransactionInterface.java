 package atminterface;
import java.util.ArrayList;
import java.util.Scanner;

public class ATMTransactionInterface{
		// TODO Auto-generated method stub
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        // Login credentials and initial balance
		        String correctId = "user1";
		        String correctPin = "1234";
		        double balance = 1000.0;
		        ArrayList<String> history = new ArrayList<>();

		        System.out.println("=== Welcome to ATM ===");

		        // 1. Login Check (3 attempts)
		        boolean loggedIn = false;
		        for (int i = 1; i <= 3; i++) {
		            System.out.print("Enter User ID: ");
		            String id = sc.next();
		            System.out.print("Enter PIN: ");
		            String pin = sc.next();

		            if (id.equals(correctId) && pin.equals(correctPin)) {
		                loggedIn = true;
		                System.out.println("\nLogin Successful!");
		                break;
		            } else {
		                System.out.println("Wrong ID or PIN. Attempts left: " + (3 - i) + "\n");
		            }
		        }

		        if (!loggedIn) {
		            System.out.println("Account locked. Too many failed attempts.");
		            sc.close();
		            return;
		        }

		        // 2. Main ATM Men
		        int choice = 0;
		        while (choice != 5) {
		            System.out.println("\n--- ATM MENU (Balance: ₹" + balance + ") ---");
		            System.out.println("1. Transaction History");
		            System.out.println("2. Withdraw");
		            System.out.println("3. Deposit");
		            System.out.println("4. Transfer");
		            System.out.println("5. Quit");
		            System.out.print("Choose an option: ");
		            choice = sc.nextInt();

		            switch (choice) {
		                case 1:
		                    System.out.println("\n--- Transaction History ---");
		                    if (history.isEmpty()) {
		                        System.out.println("No transactions yet.");
		                    } else {
		                        for (String record : history) {
		                            System.out.println(record);
		                        }
		                    }
		                    break;

		                case 2:
		                    System.out.print("Enter amount to withdraw: ");
		                    double withdrawAmt = sc.nextDouble();
		                    if (withdrawAmt > 0 && withdrawAmt <= balance) {
		                        balance -= withdrawAmt;
		                        history.add("Withdrawn: ₹" + withdrawAmt);
		                        System.out.println("Please collect your cash.");
		                    } else {
		                        System.out.println("Invalid amount or Insufficient Balance.");
		                    }
		                    break;

		                case 3:
		                    System.out.print("Enter amount to deposit: ");
		                    double depositAmt = sc.nextDouble();
		                    if (depositAmt > 0) {
		                        balance += depositAmt;
		                        history.add("Deposited: ₹" + depositAmt);
		                        System.out.println("Amount deposited successfully.");
		                    } else {
		                        System.out.println("Invalid amount.");
		                    }
		                    break;

		                case 4:
		                    System.out.print("Enter recipient User ID: ");
		                    String recipient = sc.next();
		                    System.out.print("Enter amount to transfer: ");
		                    double transferAmt = sc.nextDouble();
		                    if (transferAmt > 0 && transferAmt <= balance) {
		                        balance -= transferAmt;
		                        history.add("Transferred: ₹" + transferAmt + " to " + recipient);
		                        System.out.println("Transfer successful!");
		                    } else {
		                        System.out.println("Invalid amount or Insufficient Balance.");
		                    }
		                    break;

		                case 5:
		                    System.out.println("Thank you for using the ATM. Goodbye!");
		                    break;

		                default:
		                    System.out.println("Invalid choice. Please enter 1 to 5.");
		            }
		        }
		        sc.close();
		    }
		}
