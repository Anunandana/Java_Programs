package p1;

public class Hello {

	public static void main(String arg[]) {
		
		Sample obj1=new Sample();
		Sample obj2=new Sample();
		
		obj1.a=10;
		obj1.b=10;
		
		obj2.a=15;
		obj2.b=14;
		
		obj1.calculateSum();
		obj2.calculateSum();
		obj1.display();
		obj2.display();
		
	}
}
