package arraypack;

public class EnhancedForLoop {

	public static void main(String[] args) {
		
		int[] arr = {1,2,3,4};
		
		for(int num : arr) {
			//System.out.println(num);  //print array values
			num = 5; //this changes only the local variable 'num' not the array element.
					//here num is just a copy of array elements value. changing it doesn't update the actual array
			System.out.print(num+" ");
		}
		System.out.println();
		for(int i=0;i<4;i++) {
			System.out.print(arr[i]+" ");
		}

	}

}
