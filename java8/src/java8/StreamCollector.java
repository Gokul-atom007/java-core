package java8;
import java.util.*;
import java.util.stream.Collectors;
public class StreamCollector {
	public static void main(String[] args) {
		List<Integer> num=Arrays.asList(10,20,30,40,50);
		String result=num.stream().filter(n->n>25).map(String::valueOf).collect(Collectors.joining(" "));
		System.out.println(result);
	}

}
