package operatorspack;

public class ShiftOperator {

	public static void main(String[] args) {
		
		int result;
		int num = 5;
		System.out.println("Binary of "+num+"= "+Integer.toBinaryString(num));
		
		result = num >> 3;
		System.out.println("Right shift : " +num+ ">> 3 => "+result);// 5/8
		System.out.println("Binary of "+result+" = "+Integer.toBinaryString(result));
		
		result = num << 3;
		System.out.println("Right shift : " +num+ "<< 3 => "+result);// 5*8
		System.out.println("Binary of "+result+" = "+Integer.toBinaryString(result));

	}

}
