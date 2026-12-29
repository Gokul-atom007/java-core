package java8;
interface Message{
	void display(String name);
}

public class interLamda {
	public static void main(String[] args) {
		Message m= name-> {
			System.out.println("Welcome to"+name);
		};
		m.display("java");
	}

}
