package arraypack;

public class PrimeArray {

	public static void main(String[] args) {
		int[] arr = {3,67,90,7,12,4,6,44,77,8,10};
		int[] primeArr = new int[3];
		int k=0;
		for(int i=0;i<arr.length;i++) {
			int count = 0;
			for(int j=1;j<=arr[i];j++) {
				if(arr[i]%j==0) {
					count++;
				}
			}
			if(count==2) {
				primeArr[k] = arr[i];
				k++;
			}
		
		}
		System.out.println("PRIME NUMBER ARRAY:");
		for(int i=0;i<primeArr.length;i++) {
			System.out.print(primeArr[i]+"  ");
		}

	}

}
