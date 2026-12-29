package java8;
import java.util.function.*;
public class PreAnd {
	public static void main(String[] args) {
	Predicate<Integer> marks=m -> m>20;
	Predicate<Integer> marks1=m -> m<50;
	System.out.println(marks.and (marks1).test(23));
	}

}
