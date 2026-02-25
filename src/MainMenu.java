import java.util.Scanner;

public class MainMenu {

    private Scanner sc = new Scanner(System.in);
    private UserService userService;
    private ExpenseService expenseService;

    public MainMenu(UserService userService, ExpenseService expenseService) {
        this.userService = userService;
        this.expenseService = expenseService;
    }

    public void start() {

        while (true) {

            System.out.println("\n===== Expense Splitter =====");
            System.out.println("1. Add User");
            System.out.println("2. Show Balance");
            System.out.println("3. Add Expense");
            System.out.println("4. View Expenses");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:

                    userService.addUser(sc);
                    break;

                case 2:
                    expenseService.showBalances();
                    break;

                case 3:
                    expenseService.addExpense(sc);
                    break;

                case 4:
                    expenseService.viewExpenses();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
