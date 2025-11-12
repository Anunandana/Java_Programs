
public class B extends A{

	B(){
		//super(2);
		System.out.println("This is constructor of B");
	}
	
	B(int b){
		super(2);
		System.out.println("This is paremeterised constructor of B");
	}
	
	
	
	public static void main(String[] args) {
		
		B b=new B(2);
		//b.display();
		}
	
}
