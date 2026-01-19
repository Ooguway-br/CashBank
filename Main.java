package Abstration.CashBank;

import java.util.Scanner;

public class Main {

    private final static Scanner scanner = new Scanner(System.in);
    private static SpecialCheck account;

    public static void main(String[] args){

        scanner.useDelimiter("\\n");

        System.out.println("Enter your initial balance: ");
        double initialBalance = scanner.nextDouble();
        account = new SpecialCheck(initialBalance);

        var option = -1;

        do {

            System.out.println("\n---- BANKING MENU ---- ");
            System.out.println(" --> 1 - Check balance. ");
            System.out.println(" --> 2 - Check special check. ");
            System.out.println(" --> 3 - Deposit money. ");
            System.out.println(" --> 4 - Withdraw money. ");
            System.out.println(" --> 5 - Pay a bill. ");
            System.out.println(" --> 6 - Check if the account is using overdraft. ");
            System.out.println(" --> 0 - Exit ");
            System.out.println(" ---- Choose one option ---- ");

            option = scanner.nextInt();

            switch (option){
                case 1:
                    System.out.println("Current Balance: US$ " + account.CheckYourBalance());
                    break;

                case 2:
                    System.out.println("Available Special Check: US$ " + account.CheckSpecialBankCheck());
                    break;

                case 3:
                    System.out.println("Enter deposit amount:");
                    account.deposit(scanner.nextDouble());
                    break;

                case 4:
                    System.out.println("Enter withdraw amount:");
                    account.WithDraw(scanner.nextDouble());
                    break;

                case 5:
                    System.out.println("Enter bill amount:");
                    account.PayBill(scanner.nextDouble());
                    break;

                case 6:
                    if (account.thisUsedSpecialCheck()) {
                        System.out.println("Yes, the account is using overdraft.");
                    } else {
                        System.out.println("No, the account is not using overdraft.");
                    }
                    break;

                case 0:
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Option.");

            }

        } while (true);
    }
}
