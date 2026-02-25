import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;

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
    private List<BalanceEntry> finalSummary()
    {   HashMap<String,UserBalance> balances = getFinalUserBalance();
        List<BalanceEntry> finalEntries = new ArrayList<>();
        PriorityQueue<UserBalance> maxCreditor =
                new PriorityQueue<>(
                        (a, b) -> Double.compare(b.getGets(), a.getGets())
                );

        PriorityQueue<UserBalance> maxDebitor =
                new PriorityQueue<>(
                        (a, b) -> Double.compare(b.getOwes(), a.getOwes())
                );

        for(UserBalance balance : balances.values())
        {
            if(balance.getOwes() > 0)
            {
                maxDebitor.add(balance);
            }
            else if(balance.getGets() > 0) {
                maxCreditor.add(balance);
            }
        }
        while(!maxCreditor.isEmpty() && !maxDebitor.isEmpty())
        {
            UserBalance creditor = maxCreditor.poll();
            UserBalance debitor = maxDebitor.poll();
            if(creditor.getGets()>= debitor.getOwes())
            {
                double amountPaid  = debitor.getOwes();
                double amountRemaining = creditor.getGets() - amountPaid;
                creditor.setGets(amountRemaining);
                debitor.setOwes(0);
                finalEntries.add(new BalanceEntry(
                        debitor.getUserId() , creditor.getUserId(), amountPaid
                ));
            }
            else {
                double amountPaid  = creditor.getGets();
                double amountRemaining = debitor.getOwes() - amountPaid;
                creditor.setGets(0);
                debitor.setOwes(amountRemaining);
                finalEntries.add(new BalanceEntry(
                        debitor.getUserId() , creditor.getUserId(), amountPaid
                ));
            }
            if(creditor.getGets()>0)
            {
                maxCreditor.offer(creditor);
            }
            if(debitor.getOwes()>0)
            {
                maxDebitor.offer(debitor);
            }
        }
        return finalEntries;
    }
    private HashMap<String,UserBalance> getFinalUserBalance()
    {
        HashMap<String,UserBalance> finalUserBalance = new HashMap<>();
        List<User> allUsers = userService.getAllUsers();
        for(User user : allUsers)
        {
            finalUserBalance.put(user.getId() , new UserBalance(
                    user.getId(),0.0  ,0.0
            ));
        }
        for(User user : allUsers)
        {
            String from = user.getId();

            List<BalanceEntry> entries = expenseService.getEntries(from);
            for(BalanceEntry balanceEntry : entries)
            {

                String to = balanceEntry.getTo();
                double amount = balanceEntry.getAmount();
                finalUserBalance.get(from).setOwes(finalUserBalance.get(from).getOwes() + amount);
                finalUserBalance.get(to)
                        .setGets(finalUserBalance.get(to).getGets() + amount);
            }
        }

        for(UserBalance userBalance : finalUserBalance.values())
        {
            double owe =  userBalance.getOwes();
            double gets = userBalance.getGets();
            if(owe >= gets)
            {
                userBalance.setOwes(userBalance.getOwes() - gets);
                userBalance.setGets(0);
            }
            else {
                userBalance.setOwes(0);
                userBalance.setGets(
                        userBalance.getGets() - owe
                );
            }
        }
        return finalUserBalance;
    }

}
