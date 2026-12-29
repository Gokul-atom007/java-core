package Arr;

public class Threds {
	public static void main(String[] args) {
		Runnable r=()->{
			System.out.println("Hello World 8");
		};
		r.run();
	}

}
