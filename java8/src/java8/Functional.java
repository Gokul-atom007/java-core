package java8;
interface Message1{
	void show();
}
public class Functional {
	public static void main(String[] args) {
		Message1 m=new Message1() {
			public void show() {
				System.out.println("I am Gokul");
			}
		};
		m.show();
	}

}
