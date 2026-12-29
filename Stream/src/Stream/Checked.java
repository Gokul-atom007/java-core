package Stream;
import java.io.*;
public class Checked {
public static void main(String[] args) {
	try {
		FileReader file=new FileReader("Student.txt");
		System.out.println("File opeby Gokul");
		file.close();
	}
	catch(IOException e) {
		System.out.println(e.getMessage());
	}
 }
}
