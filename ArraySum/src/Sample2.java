import java.util.HashSet;
import java.util.Set;

public class Sample2 {

	public static int[] twoNumberSum(int[] array, int target) {
		
		Set<Integer> nums = new HashSet<>();
		
		for(int i=0;i<array.length;i++) {
			int num=array[i];
			int match=target-num;
			
			if(nums.contains(match)) {
				return new int[] {num,match};
			}
			else {
				nums.add(num);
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
