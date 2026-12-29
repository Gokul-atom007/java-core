package java8;
interface Cal{
	int multiply(int a,int b);
}

public class WithoutFlo {
	public static void main(String[] args) {
		Cal c=(e,d)-> e*d;
		System.out.println(c.multiply(3,9));
	}

}
