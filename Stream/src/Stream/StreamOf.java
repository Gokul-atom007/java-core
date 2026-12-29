package Stream;

import java.util.stream.*;

public class StreamOf {
	public static void main(String[] args) {
		Stream s=Stream.of("Gokul","Sreenu","Chandu");
		s.forEach(System.out::println);
	}
}
