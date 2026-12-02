package arraypack;

import java.util.Arrays;

public class SimpleArray {

	public static void main(String[] args) {
		int[] anArray = new int[5];
		int[] array = {1,2,3,4,5,6};
		anArray[0] = 45;
		anArray[2] = 100;
		anArray[4] = 135;
		System.out.println(Arrays.toString(anArray)); //s.o.p(arr) - memory representation is printed instead of value because it is an object reference
		System.out.println(Arrays.toString(array));
		
		for(int index = 0;index<anArray.length;index++) {
			System.out.println(anArray[index]);
		}
		
		System.out.println("Second array");
		for(int index = 0;index<array.length;index++) {
			System.out.println(array[index]);
		}
	}
}