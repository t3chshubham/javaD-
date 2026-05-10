


//Create an abstract class Payment:

    //Declare an abstract method makePayment()

   // Define a concrete method printReceipt() to display a success message

//Create two subclasses:

//    CreditCardPayment

  //  PayPalPayment

// Both classes should implement the makePayment() method with appropriate messages

//Create a main class PaymentDemo:

   // Create objects using reference of abstract class

   // Call makePayment() and printReceipt() methods for both payment types


abstract class Payment{
	abstract void makePayment();
	abstract void printRecipt(){
		System.out.println("eafdfa")
	}
}