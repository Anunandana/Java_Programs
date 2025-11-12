
public class SampleThread extends Thread {

	int a;
	
	SampleThread(int a){
		this.a=a;
	}
	
	public void run() {
		
		for(int i=0;i<9;i++) {
			System.out.println("This is "+i+"th turn");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
}
