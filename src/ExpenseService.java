import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

public class ExpenseService {
    private final HashMap<Integer, Expense> expenses;

    private final HashMap<String,List<BalanceEntry>> groupExpenses;
    public ExpenseService() {
        this.groupExpenses = new HashMap<>();

        expenses = new HashMap<>();
    }
    public void addExpense(Expense expense) {

        expenses.put(expense.getId(), expense);

        double splitAmount =
                expense.getAmount() / expense.getParticipants().size();

        for (String participant : expense.getParticipants()) {

            if (participant.equals(expense.getUserId())) {
                continue; // skip payer
            }

            groupExpenses
                    .computeIfAbsent(participant, k -> new ArrayList<>());
            groupExpenses.get(participant).add(new BalanceEntry(
                    participant,
                    expense.getUserId(),
                    splitAmount
            ));

        }
    }
    public List<Expense> getAllExpenses() {
        return  new ArrayList<>(this.expenses.values());
    }
    public List<BalanceEntry> getEntries(String userId) {
        return this.groupExpenses.getOrDefault(userId,new ArrayList<>());
    }
    public List<BalanceEntry> getAllEntries() {

        List<BalanceEntry> allEntries = new ArrayList<>();

        for (List<BalanceEntry> entries : groupExpenses.values()) {
            allEntries.addAll(entries);
        }

        System.out.println(allEntries);

        return allEntries;
    }
}
