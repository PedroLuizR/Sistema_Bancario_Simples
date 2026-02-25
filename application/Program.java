import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Program {
   public static void main(String[] args) throws ParseException {
      Scanner sc = new Scanner(System.in);
      SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

      System.out.print("Nome do cliente: ");
      String nomeString = sc.nextLine();
      System.out.print("CPF do cliente: ");
      String cpfString = sc.nextLine();
      Customer customer = new Customer(nomeString, cpfString);

      System.out.print("Digite o número da conta: ");
      String numeroConta = sc.nextLine();
      System.out.print("Saldo Inicial/Primeiro depósito: ");
      double saldoInicial = sc.nextDouble();
      BankAccount contaBanco = new BankAccount(numeroConta, saldoInicial);
      BankSystem sistemaBanco = new BankSystem(customer, contaBanco);

      System.out.print("Quantas transações foram feitas? ");
      int n = sc.nextInt();
      sc.nextLine();

      for(int i = 1; i <= n; i++){
         System.out.println("Digite as informações da transação: " + i);
         System.out.print("Tipo da transação: (DEPOSIT, WITHDRAWAL,TRANSFER): ");
         TransactionType tipoTransacao = TransactionType.valueOf(sc.nextLine());
         System.out.print("Valor: ");
         double valor = sc.nextDouble();
         sc.nextLine();
         System.out.print("Data da transação (DD/MM/YYYY): ");
         Date dataTransacao = sdf.parse(sc.next());
         sc.nextLine();
         System.out.print("Descrição da transação: ");
         String descricao = sc.nextLine();
         if(tipoTransacao == TransactionType.DEPOSIT) contaBanco.deposit(valor, dataTransacao, descricao);
         if(tipoTransacao == TransactionType.WITHDRAWAL || tipoTransacao == TransactionType.TRANSFER){
            try{
               contaBanco.withdraw(valor, dataTransacao, descricao);
            }catch(Exception e){
               System.out.println(e.getMessage());
            }
         }
      }
      
      System.out.println();
      System.out.print("Digite o mês e o ano para listar todas as transações foram feitas (MM/YYYY): ");
      String mesEAno = sc.next();
      int mes = Integer.parseInt(mesEAno.substring(0, 2));
      int ano = Integer.parseInt(mesEAno.substring(3));
      sistemaBanco.printStatement(ano, mes);

      sc.close();
   }
}
