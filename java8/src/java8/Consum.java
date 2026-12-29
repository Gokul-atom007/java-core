package java8;
import java.util.function.Consumer;
public class Consum {
	public static void main(String[] args) {
		Consumer<String> s=name -> System.out.println("Welcome : "+name);
		Consumer<Integer> s1=name -> System.out.println("Marks : "+name);
		s.accept("Gokul");
		s1.accept(19);
	}

}
