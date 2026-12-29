package inter;
import java.util.*;
public class Hashset {
public static void main(String[] args) {
	LinkedHashSet<String> name=new LinkedHashSet<>();
	name.add("Gokul");
	name.add("Sreenu");
	name.add("Chandu");
	System.out.println(name);
	for(String s:name) {
		System.out.println(s);
	}
	
}
}
