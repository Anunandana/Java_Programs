
public class Sample {

	int a,b,c,d;
	
	Sample(int a,int b){
		
		this.a=a;
		this.b=b;
		c=a;
		d=b;
		display();
	}
	
	void display() {
		System.out.println("a="+a+" b="+b+" c="+c+" d="+d);
	}
}
