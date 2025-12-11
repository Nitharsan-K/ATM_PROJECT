import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        ATM atm = new ATM();

        System.out.println("\n===== ATM LOGIN =====");
        System.out.print("Username: ");
        String user = s.nextLine();
        System.out.print("PIN: ");
        String pin = s.nextLine();

        if (!atm.login(user, pin)) {
            System.out.println("Invalid Login!");
            s.close(); 
            return;
        }

        while (true) {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("6. Change PIN");
            System.out.println("5. Exit");
            System.out.print("Choose Option: ");

            int ch = s.nextInt();

            switch (ch) {
                case 1:
                    System.out.println("Balance: " + atm.checkBalance());
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    double damt = s.nextDouble();
                    atm.deposit(damt);
                    break;

                case 3:
                    System.out.print("Enter amount: ");
                    double wamt = s.nextDouble();
                    atm.withdraw(wamt);
                    break;

                case 4:
                    atm.transactionHistory();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    s.close();
                    return;

                case 6:
                    s.nextLine(); // clear buffer
                    System.out.print("Enter Old PIN: ");
                    String oldPin = s.nextLine();
                    System.out.print("Enter New PIN: ");
                    String newPin = s.nextLine();

                    atm.changePin(oldPin, newPin);
                    break;

                default:
                    System.out.println("Invalid Option!");
            }
        }
    }
}
