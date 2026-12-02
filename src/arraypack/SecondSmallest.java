package arraypack;

public class SecondSmallest {

	public static void main(String[] args) {
		int[] arr = {3,67,90,7,12,4,6,44,77,8,10};
		
		int smallest = arr[0];
		int secondSmallest = 0;
		for(int i=0;i<arr.length;i++){
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]>arr[j]) {
					smallest = arr[j];
					arr[j] = arr[i];
					arr[i] = smallest;
				}
				
			}	
		}
		secondSmallest = arr[1];
		System.out.println("SECOND SMALLEST ELEMENT: "+secondSmallest);

	}

}
