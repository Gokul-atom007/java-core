package Arr;
import java.util.*;
public class problem1 {
public static void main(String[] args) {
	LinkedList<Integer> num=new LinkedList<>();
	num.add(7);
	num.add(77);
	num.add(777);
	num.add(7777);
	num.add(77777);	
	System.out.println(num);
	num.addFirst(0);
	num.addLast(777777);
	System.out.println(num);
	num.removeFirst();
	num.removeLast();
	for(Integer s:num) {
		System.out.println(s);
	}
	System.out.println(num);
	System.out.println(num.size());
	
}
}
