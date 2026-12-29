package java8;
import java.util.*;
public class Stream {
	public static void main(String[] args) {
		List<Integer> num=Arrays.asList(10,20,30,40,50);
		num.stream().filter(n->n>25).forEach(System.out::println);
		
	}

}
