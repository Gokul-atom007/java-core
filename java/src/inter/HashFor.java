package inter;
import java.util.LinkedHashMap;
public class HashFor {
	public static void main(String[] args) {
		LinkedHashMap<Integer,String> s= new LinkedHashMap<>();
		s.put(10,"Gokul");
		s.put(22,"Sreenu");
		s.put(23,"Chandu");
		s.put(24,"Manoj");
		Object[] keys = s.keySet().toArray();
		for(int i=0;i<keys.length;i++) {
			Integer key=(Integer)keys[i];
			String value=s.get(key);
			System.out.println("id:"+key+" "+"Name"+ " :"+value);
			
		}
		
		
		
	}
	

}
