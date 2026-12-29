package java8;
import java.util.stream.*;
public class StreamGenerate {
	public static void main(String[] args) {
		Stream.generate(()->"java")
		.limit(5)
		.forEach(System.out::println);
	}

}

