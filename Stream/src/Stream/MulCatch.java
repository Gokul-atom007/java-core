package Stream;

public class MulCatch {
	public static void main(String[] args) {
		try {
			int a=10/10;
			int arr[]= {10,20,30};
			System.out.println(arr[4]);
		}
		catch(ArithmeticException e) {
			System.out.println("Arithmetic Exception");
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
		catch(Exception e) {
			System.out.println("General Error");
		}
	}

}
