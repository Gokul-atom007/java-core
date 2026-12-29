package java8;
interface Calculator{
	int add(int a,int b);
}

public class mulparameter {
	public static void main(String[] args) {
		Calculator c=(e,d)->{
			return e+d;	
		};
		System.out.println(c.add(7,77));
	}

}
