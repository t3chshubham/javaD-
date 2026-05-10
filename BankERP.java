public class BankERP{
   public static void main(String[] args){
      Customer c1=new Customer("SBI100012", "Anil Thapa", 25000.0);
      Customer c2=new Customer("SBI10003", "Alina Sharma", 28000.0);
      c1.deposit(3400);
      c1.deposit(200);
      c1.deposit(5000);
      c1.withdraw(20000);
      c1.withdraw(20000);
      System.out.println("Balance of customer "+c1.cust_name+" is Rs."+c1.balance);
			

   }
}