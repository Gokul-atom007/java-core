package Stream;

public class ErrorHandling {
	public static void main(String[] args) {
		try {
			int a=10;
			int b=0;
			int c=a/b;
			System.out.println(c);
		}
		catch(Exception e) {
			System.out.println("can't divide by zero");
			System.out.println(e.getMessage());
		}
	}

}
