import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        int choice;
        int userId = -1;
        String accNo = null;

        while (true) {
            System.out.println("\n1.Register  2.Login  3.Exit");
            choice = sc.nextInt();

            if (choice == 1) {
                userId = UserService.registerUser();
                accNo = AccountService.createAccount(userId);
            }
            else if (choice == 2) {
                userId = UserService.loginUser();
                if (userId != -1) {
                    System.out.println("Login successful");
                    accNo = AccountService.createAccount(userId);
                } else {
                    System.out.println("Invalid credentials");
                }
            }
            else {
                break;
            }

            while (userId != -1) {
                System.out.println("\n1.Deposit 2.Withdraw 3.Balance 4.History 5.Logout");
                int ch = sc.nextInt();

                switch (ch) {
                    case 1 -> AccountService.deposit(accNo, sc.nextDouble());
                    case 2 -> AccountService.withdraw(accNo, sc.nextDouble());
                    case 3 -> AccountService.checkBalance(accNo);
                    case 4 -> TransactionService.showHistory(accNo);
                    case 5 -> userId = -1;
                }
            }
        }
    }
}
