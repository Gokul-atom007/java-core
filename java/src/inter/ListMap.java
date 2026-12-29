package inter;
import java.util.LinkedHashMap; 
public class ListMap {
	public static void main(String[] args) {
		LinkedHashMap<Integer,String> s= new LinkedHashMap<>();
		s.put(10,"Gokul");
		s.put(20,"Sreenu");
		s.put(30,"Chandu");
		s.put(40,"Manoj");
		System.out.println(s);
		System.out.println(s.containsKey(10));
		System.out.println(s.containsValue("Sreenu"));
		System.out.println(s.getOrDefault(10, "Not Found"));
		s.remove(10);
		s.replace(40,"GOkul");
		System.out.println(s);
		s.clear();
		System.out.println(s);
		System.out.println(s.isEmpty());
	}

}
