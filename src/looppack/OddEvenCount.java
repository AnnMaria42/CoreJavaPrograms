
package looppack;

public class OddEvenCount {

	public static void main(String[] args) {
		int oddCount = 0;
		int evenCount = 0;
		for(int i=1;i<=25;i++) {
			if(i%2==0) 
				evenCount++;
			else
				oddCount++;
			
		}
		System.out.println("Count of odd numbers : "+oddCount);
		System.out.println("Count of even numbers : "+evenCount);
	}

}
