package Arr;
import java.util.*;
public class problem {
	public static void main(String[] args) {
		ArrayList<String> str=new ArrayList<>();
		str.add("Ravi");
		str.add("Kiran");
		str.add("Rahul");
		str.add("Suresh");
		System.out.println(str);
		str.add(2,"Arun");
		System.out.println(str);
		System.out.println(str.size());
		for(String d:str) {
			System.out.println(d);
		}
		
	}

}
