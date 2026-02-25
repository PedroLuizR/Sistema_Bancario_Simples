import java.util.Date;

public class Transaction {
   private Double amount;
   private TransactionType type;
   private Date date;
   private String description;

   public Transaction(Double amount, TransactionType type, Date date, String description) {
      this.amount = amount;
      this.type = type;
      this.date = date;
      this.description = description;
   }

   public Double getAmount() {
      return amount;
   }

   public TransactionType getType() {
      return type;
   }

   public Date getDate() {
      return date;
   }

   public String getDescription() {
      return description;
   }

   public double getSignedAmount() {
      if (type == TransactionType.DEPOSIT)
         return amount;
      else if (type == TransactionType.WITHDRAWAL || type == TransactionType.TRANSFER)
         return -amount;
      return 0.0;
   }
}
