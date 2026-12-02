package arraypack;

public class SumArray {

	public static void main(String[] args) {
		int[] arr = {3,67,90,7,12,4,6,44,77,8,10};
		int sum = 0;
		for(int i=0;i<arr.length;i++) {
			sum+=arr[i];
		}
		System.out.println("Sum of array : "+sum);

	}

}
