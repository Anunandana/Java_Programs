
public class Sample {

	public static int[] ReturnEx(int[] array, int target) {
		 
		int j=array.length-1;
		
		for(int i=0;i!=j;i++) {
			if(array[i]==target) {
				if(array[j]==target) {
					while(array[j]==target) {
						j--;
					}
				}
				int temp = array[j];
				array[j]=array[i];
				array[i]=temp;
 			}
		}
		
		return array;
	}
	
	public static void main(String[] args) {
		
		int[] array= {6,1,6,8,10,4,15,6,3,6,6};
		int target=6;
		int[] arr=ReturnEx(array,target);
		
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
	}
	
}
