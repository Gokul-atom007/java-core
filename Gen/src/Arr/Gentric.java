package Arr;
class Gen<T>{
	private T value;
	 public void setValue(T value) {
		this.value=value;
	}
	public T getValue() {
		return value;
	}
}

public class Gentric {
	public static void main(String[] args) {
		Gen<Integer> g=new Gen<>();
		g.setValue(100);
		System.out.println(g.getValue());
		Gen<String> s=new Gen<>();
		s.setValue("Gokul");
		System.out.println(s.getValue());
	}

}
