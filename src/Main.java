//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ExpenseService expenseService = new ExpenseService();
        UserService userService = new UserService();
        BalanceService balanceService = new BalanceService(
                expenseService , userService
        );
        MainMenu menu = new MainMenu(
                userService , expenseService , balanceService
        );
        menu.start();
    }
}