package Coustum;
class InsufficentBalanceException extends Exception{
	InsufficentBalanceException(String Message){
		super(Message);
	}
}
public class CoustumExcep {
	static void withdraw(int balance,int amount) throws InsufficentBalanceException{
		if(amount>balance) {
			throw new InsufficentBalanceException(
					"Insufficient balance");
			
		}
		System.out.println(amount+" : Withdraw Complete ");
	}
	public static void main(String[] args) {
		int balance=1000;
		try {
			withdraw(balance,1000);
		}
		catch(InsufficentBalanceException e){
			System.out.println(e.getMessage());
			
		}
	}

}
