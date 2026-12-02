package arraypack;

public class ArrauProgramOne {

	public static void main(String[] args) {
		int[] array = {23,5,78,0,-2,4,-12,73,0,-89,-34};
		int zeroCount = 0;
		int negativeCount = 0;
		int positiveCount = 0;
		for(int i=0;i<array.length;i++) {
			if(array[i]>0)
				positiveCount++;
			else if(array[i]<0)
				negativeCount++;
			else
				zeroCount++;
		}
		System.out.println("ZERO COUNT: "+zeroCount);
		System.out.println("POSITIVE COUNT: "+positiveCount);
		System.out.println("NEGATIVE COUNT: "+negativeCount);

	}

}
