package Stream;
import java.util.funtion.Consumer;  
public class sta {
	static void display(String name) {
		System.out.println(name);
	}
public static void main(String[] args) {
	Consumer<String> c=Static::display;
	c.accept("Gokul");

}
