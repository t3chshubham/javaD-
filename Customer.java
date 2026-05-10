public class Customer{

    //instance variable
    String accountNumber;
    String cust_name;
    double balance;
    int transactions;

    //constructor to initialize the instance variable
    public Customer(String accountNumber, String cust_name, double balance){
         this.accountNumber=accountNumber;
         this.cust_name=cust_name;
         this.balance=balance;
         transactions=0; 
    }

    //method to deposit
    public void deposit(double depositAmount){
         if(depositAmount > 0){
             balance=balance+depositAmount;
             System.out.println("Sucessfully Deposited!");
             transactions++;
         }else{
             System.out.println("Invalid Deposited Amount, try again.");

         }
    }

    //method to withdraw
    public void withdraw(double withdrawAmount){
          if(withdrawAmount <= balance){
               balance=balance-withdrawAmount;
               transactions++;
               System.out.println(withdrawAmount+" has been withdrawn.");
          }else{
              System.out.println("Insufficient balance or invalid amount.");
          }
    }

    //method to display customer information
    public void customerDetails(){
	System.out.print("\nAccount Number \tCustomer Name \tBalance \tNo. of Transactions \n");
        System.out.print(accountNumber + "\t" + cust_name + "\t" +balance + "\t\t" +transactions + "\n");

    }


	public boolean transactionFee (float feePerTransaction){
		if(transactions >0){
			float totalTransactionFee=transactions * feePerTransaction;
		if(totalTnansactionFee‹=balance){
			balance=balance-totalTransactionFee;
			System.out println(totalTransactionFee+" has been deducted for transaction charge");
			true;
		}else{
			System.out printin("you dont have enough balance for tracation fee return false;
		}else{
		System. out printin("No transaction found!");
		return false;
	}
}