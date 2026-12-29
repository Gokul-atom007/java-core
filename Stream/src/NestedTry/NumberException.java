package NestedTry;

public class NumberException {
	public static void main(String[] args) {
		String name="Gokul";
		try {
			int number=Integer.parseInt(name);
			System.out.println(number);
		}
		catch(NumberFormatException e) {
			System.out.println("Invalid number format");
			System.out.println(e.getMessage());
			
		}
	}

}
