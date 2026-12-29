package Arr;
interface Data<T>{
	void display(T vlaue);
}
class MyData<T> implements Data<T>{
	public void display(T value) {
		System.out.println(value);
	}
	
}
public class InterGen {
	public static void main(String[] args) {
		MyData<Integer> ob=new MyData<>();
		ob.display(100);
	}

}
