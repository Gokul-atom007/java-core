package Arr;
public class GenArr {
	public static <T> void printArr(T arr[]) {
		for(T val:arr) {
		System.out.println(val);	
	}
}
	public static void main(String[] args) {
		Integer number[]= {10,20,30};
		System.out.println(number);
		number.printArr(Integer number[]);
		String name[]= {"Gokul","Sreenu","chandu"};
		System.out.println(name);
}
}