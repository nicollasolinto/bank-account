package application;

import model.entities.Account;
import model.exceptions.DepositException;
import model.exceptions.WithdrawException;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Account account = createAccount(sc);

        boolean executar = true;
        while (executar) {

            showMenu();

            try {
                System.out.println();
                System.out.print("Enter the number of the desired operation: ");
                int operacao = sc.nextInt();

                switch (operacao) {
                    case 1:
                        System.out.println();
                        System.out.println(account);
                        break;

                    case 2:
                        executeDeposit(account, sc);
                        break;

                    case 3:
                        executeWithdraw(account, sc);
                        break;

                    case 4:
                        executeChangeWithdrawLimit(account, sc);
                        break;

                    case 5:
                        System.out.println();
                        System.out.println("Closing the program...");
                        executar = false;
                        break;

                    default:
                        System.out.println("Invalid option. Please try again");
                }
            }
            catch (InputMismatchException e) {
                System.out.println("Input error. Returning to the menu.");
                sc.nextLine();
            }
        }

        sc.close();
    }

    public static Account createAccount(Scanner sc) {
        while (true) {
            try {
                System.out.println("Enter account data");
                System.out.print("Account number: ");
                int number = sc.nextInt();
                System.out.print("Account holder: ");
                sc.nextLine();
                String holder = sc.nextLine();
                System.out.print("Initial balance: ");
                double balance = sc.nextDouble();
                System.out.print("Withdraw limit: ");
                double withdrawLimit = sc.nextDouble();

                return new Account(number, holder, balance, withdrawLimit);

            }
            catch (InputMismatchException e) {
                System.out.println("Input error. Returning to the menu.");
                sc.nextLine();
            }
            catch (IllegalArgumentException e) {
                System.out.println("Invalid data " + e.getMessage() + ". Please try again");
            }
        }
    }

    public static void showMenu() {
        System.out.println();
        System.out.println("--------MENU--------");
        System.out.printf("1 - View account details%n" +
                "2 - Make a deposit%n" +
                "3 - Make a withdraw%n" +
                "4 - Change withdraw limit%n" +
                "5 - Exit the program%n");
    }

    public static void executeDeposit(Account account, Scanner sc) {
        try {
            System.out.println();
            System.out.print("Enter amount for deposit: ");
            double amount = sc.nextDouble();

            account.deposit(amount);

            System.out.println();
            System.out.printf("Deposit successfully completed, updated balance: $ %.2f%n", account.getBalance());
        }
        catch (InputMismatchException e) {
            System.out.println("Input error. Returning to the menu.");
            sc.nextLine();
        }
        catch (DepositException e) {
            System.out.println("Deposit error: " + e.getMessage());
            System.out.println("Returning to the menu.");
        }
    }

    public static void executeWithdraw(Account account, Scanner sc) {
        try {
            System.out.println();
            System.out.print("Enter amount for withdraw: ");
            double amount = sc.nextDouble();

            account.withdraw(amount);

            System.out.println();
            System.out.printf("Withdraw successfully completed, updated balance: $ %.2f%n", account.getBalance());
        }
        catch (InputMismatchException e) {
            System.out.println("Input error. Returning to the menu.");
            sc.nextLine();
        }
        catch (WithdrawException e) {
            System.out.println("Withdraw error: " + e.getMessage());
            System.out.println("Returning to the menu.");
        }
    }

    public static void executeChangeWithdrawLimit(Account account, Scanner sc) {
        try {
            System.out.println();
            System.out.print("Enter the new withdrawal limit amount: ");
            double amount = sc.nextDouble();

            account.changeWithdrawLimit(amount);

            System.out.println();
            System.out.printf("Exchange successfully completed, updated withdraw limit: $ %.2f%n", account.getWithdrawLimit());
        }
        catch (InputMismatchException e) {
            System.out.println("Input error. Returning to the menu.");
            sc.nextLine();
        }
        catch (WithdrawException e) {
            System.out.println("Withdraw error: " + e.getMessage());
            System.out.println("Returning to the menu.");
        }
    }
}
