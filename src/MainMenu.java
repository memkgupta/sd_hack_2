import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.Scanner;

public class MainMenu {

    private Scanner sc = new Scanner(System.in);
    private UserService userService;
    private ExpenseService expenseService;
    private BalanceService balanceService;
    public MainMenu(UserService userService, ExpenseService expenseService , BalanceService balanceService) {
        this.userService = userService;
        this.expenseService = expenseService;
        this.balanceService = balanceService;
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
                    String name = sc.nextLine();
                    userService.createUser(name , name);
                    break;

                case 2:
                    System.out.println(balanceService.getBalance());
                    break;

                case 3:

                    Expense expense = new Expense();
                    System.out.println("Paid By : \n");
                    expense.setUserId(sc.nextLine());
                    System.out.println("Amount : \n");
                    expense.setAmount(sc.nextDouble());
                    sc.nextLine();
                    System.out.println("Description : \n");
                    expense.setDescription(sc.nextLine());
                    System.out.println("Id \n");
                    expense.setId(sc.nextInt());
                    System.out.println("Participant List separated by comma ");
                    sc.nextLine();
                    expense.setParticipants(List.of(sc.nextLine().split(",")));
                    expense.setCreatedAt(Timestamp.from(Instant.now()));
                    expenseService.addExpense(expense);

                    break;

                case 4:
                    System.out.println(expenseService.getAllExpenses());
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
