
public class Sample {

	static int[] twoNumberSum(int[] array, int target) {
		
		for(int i=0;i<array.length-1;i++) {
			for(int j=i+1;j<array.length;j++) {
				if(array[i]+array[j]==target) {
					return new int[]{array[i],array[j]};
				}
			}
		}
		return new int[0];

	}
		
	
	public static void main(String[] args) {
		
		int[] array= {6,5,4,2,1};
		int target=10;
		int[] arr=twoNumberSum(array,target);
		
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
	}
}
