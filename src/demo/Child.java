package demo;

public class Child extends Parent{
	public Child() {
		//super(100);
		System.out.println("Child Default Constructor !!! ");
	}
	
	public Child (int number) {
		super(400);
		System.out.println("Child Default Constructor");
		System.out.println("Number : " + number );
	}
	public static void main(String[] args) {
		Child child = new Child(100);
	}
}
