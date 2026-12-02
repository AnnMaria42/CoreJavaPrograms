package operatorspack;

class Employee{
}

public class InstanceOfDemo {

	public static void main(String[] args) {
		
		String str = "Luminar";
		Employee obj = new Employee();
		
		System.out.println("Is str an object(instance) of String? "+(str instanceof String));
		System.out.println("Is obj an object(instance) of Employee? "+(obj instanceof Employee));
		
	}

}
