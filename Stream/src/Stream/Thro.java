package Stream;

public class Thro {
	public static void main(String[] args) {
		int age=15;
		if(age<18) {
			throw new ArithmeticException(
					"Not Eligible ot Vote"
					);
		}
		System.out.println("Eligible to Vote");
	}

}
