package NestedTry;

public class Try {
	public static void main(String[] args) {
		try {
			System.out.println("Outer Try");
			try {
				int a=10/0;
			}
			catch(ArithmeticException e) {
				System.out.println("Inner Catch");
			}
			int arr[]= {10,20};
			System.out.println(arr[4]);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage()  );
		}
	}

}
