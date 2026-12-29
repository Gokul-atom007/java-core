package Arr;
class Box<T,U>{
	private T n;
	private U r;
	public void set(T name,U roll) {
		n=name;
		r=roll;
	}
	public T getN() {
		return n;
	}
	public U getR() {
		return r;
	}
}
public class Genex {
	public static void main(String[] args) {
		Box<String,Integer> b=new Box<>();
		b.set("Gokul", 39);
		System.out.println(b.getN()+" "+b.getR());
		Box<String,Integer> b1=new Box<>();
		b1.set("Sreenu", 36);
		System.out.println(b1.getN()+" "+b1.getR());
	}

}
