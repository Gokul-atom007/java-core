package Coustum;
class InvalidAegException extends RuntimeException{
	InvalidAegException(String message){
		super(message);
	}
}
public class UncheckedExcep {
	static void checkAge(int age) {
		if(age<18) {
		throw new InvalidAegException("Age must be 18 or above");
	}
		System.out.println("Registration is completed");
	}	
public static void main(String[] args) {
	try {
		checkAge(16);
	}
	catch(InvalidAegException e) {
		System.out.println(e.toString());
		
	}
}
}
