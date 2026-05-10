public class PaymentDemo{
	public void main(String[] args){
		Payment paycard = new CreditCardPayment();
		Payment payesewa = new EsewaPayment();
		payesewa.makePayment();
		payesewa.printRecipt();
		paycard.printRecipt();
		paycard.makePayment();

		
	}
}