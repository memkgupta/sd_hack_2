import java.util.*;

public class BalanceService {
private final ExpenseService expenseService ;
private final UserServiceInterface userService ;
    public BalanceService(ExpenseService expenseService, UserServiceInterface userService)
{
    this.expenseService = expenseService;
    this.userService = userService;
}
    public List<BalanceEntry> getBalance()
    {
       return finalSummary(

       );
    }
    private List<BalanceEntry> finalSummary() {

        Map<String, Double> netMap = getFinalUserBalance();

        List<BalanceEntry> finalEntries = new ArrayList<>();

        PriorityQueue<Map.Entry<String, Double>> creditors =
                new PriorityQueue<>(
                        (a, b) -> Double.compare(b.getValue(), a.getValue())
                );

        PriorityQueue<Map.Entry<String, Double>> debtors =
                new PriorityQueue<>(
                        (a, b) -> Double.compare(a.getValue(), b.getValue())
                );

        // Separate creditors and debtors
        for (Map.Entry<String, Double> entry : netMap.entrySet()) {

            if (entry.getValue() > 0) {
                creditors.add(entry);
            } else if (entry.getValue() < 0) {
                debtors.add(entry);
            }
        }

        while (!creditors.isEmpty() && !debtors.isEmpty()) {

            Map.Entry<String, Double> creditor = creditors.poll();
            Map.Entry<String, Double> debtor = debtors.poll();

            double creditAmount = creditor.getValue();
            double debtAmount = -debtor.getValue(); // convert to positive

            double settledAmount = Math.min(creditAmount, debtAmount);

            finalEntries.add(new BalanceEntry(
                    debtor.getKey(),
                    creditor.getKey(),
                    settledAmount
            ));

            // Update remaining balances
            double newCredit = creditAmount - settledAmount;
            double newDebt = debtAmount - settledAmount;

            if (newCredit > 0) {
                creditors.add(
                        new AbstractMap.SimpleEntry<>(
                                creditor.getKey(), newCredit
                        )
                );
            }

            if (newDebt > 0) {
                debtors.add(
                        new AbstractMap.SimpleEntry<>(
                                debtor.getKey(), -newDebt
                        )
                );
            }
        }

        return finalEntries;
    }
    private Map<String, Double> getFinalUserBalance() {

        Map<String, Double> netMap = new HashMap<>();

        for (User user : userService.getAllUsers()) {
            netMap.put(user.getId(), 0.0);
        }

        for (BalanceEntry entry : expenseService.getAllEntries()) {

            netMap.merge(entry.getFrom(), -entry.getAmount(), Double::sum);
            netMap.merge(entry.getTo(), entry.getAmount(), Double::sum);
        }

//        Map<String, UserBalance> result = new HashMap<>();

//        for (Map.Entry<String, Double> entry : netMap.entrySet()) {
//
//            double net = entry.getValue();
//
//            if (net > 0) {
//                result.put(entry.getKey(),
//                        new UserBalance(entry.getKey(), 0, net));
//            } else if (net < 0) {
//                result.put(entry.getKey(),
//                        new UserBalance(entry.getKey(), -net, 0));
//            } else {
//                result.put(entry.getKey(),
//                        new UserBalance(entry.getKey(), 0, 0));
//            }
//        }

        return netMap;
    }

}
