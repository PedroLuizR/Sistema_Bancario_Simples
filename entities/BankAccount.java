import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class BankAccount {
   private String accountNumber;
   private Double balance;

   private List<Transaction> transactions = new ArrayList<>();

   public BankAccount(String accountNumber, Double balance) {
      this.accountNumber = accountNumber;
      this.balance = balance;
   }

   // Getters
   public String getAccountNumber() {
      return accountNumber;
   }

   public Double getBalance() {
      return balance;
   }

   public List<Transaction> getTransactions() {
      return transactions;
   }

   // Methods
   public void deposit(double amount, Date date, String description) {
      balance += amount;
      Transaction transaction = new Transaction(amount, TransactionType.DEPOSIT, date, description);
      addTransaction(transaction);
   }

   public void withdraw(double amount, Date date, String description) throws Exception {
      if (amount > balance) {
         throw new Exception("Saldo insuficiente");
      } else {
         balance -= amount;
         Transaction transaction = new Transaction(amount, TransactionType.WITHDRAWAL, date, description);
         addTransaction(transaction);
      }
   }

   public void addTransaction(Transaction transaction) {
      transactions.add(transaction);
   }

   public List<Transaction> getStatement(int year, int month){
      List<Transaction> transactionsYM = new ArrayList<>();
      Calendar cal = Calendar.getInstance();
      for(Transaction transaction : transactions){
         cal.setTime(transaction.getDate());
         int transactionMonth = 1 + cal.get(Calendar.MONTH);
         int transactionYear = cal.get(Calendar.YEAR);
         if(year == transactionYear && month == transactionMonth) transactionsYM.add(transaction);
      }
      return transactionsYM;
   }
}
