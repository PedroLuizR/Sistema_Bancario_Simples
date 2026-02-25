import java.util.List;

public class BankSystem {
   private Customer customer;
   private BankAccount account;

   public BankSystem(Customer customer, BankAccount account) {
      this.customer = customer;
      this.account = account;
   }

   public Customer getCustomer() {
      return customer;
   }

   public BankAccount getAccount() {
      return account;
   }

   public void printStatement(int y, int m) {
      List<Transaction> transactionState = account.getStatement(y, m);
      for (Transaction transaction : transactionState) {
         System.out.println(
               transaction.getDescription() + " | " + transaction.getType() + " | " + transaction.getSignedAmount());
      }
      System.out.println(account.getBalance());
   }
}
