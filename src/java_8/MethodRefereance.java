package java_8;

interface PaymentService{
	void makePament();
}

class DebitCard{
	
	void makePamentusingDebit() {
		System.out.println("Making payment using Debit card");
	}
}

public class MethodRefereance {
	public static void main(String[] args) {
		
		DebitCard dc=new DebitCard();
		PaymentService ps1=()-> System.out.println();
	}

}
