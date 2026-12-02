package looppack;

public class LabeledFor {

	public static void main(String[] args) {
		
		outerLoop:
			for(int i=1;i<=3;i++) {
				System.out.println("Outer Loop iteration: "+i);
	
				innerLoop:
					for(int j=1;j<=3;j++) {
						System.out.println("Inner Loop iteration: "+j);
						if(j==2) {
							System.out.println("Breaking inner loop when j = 2");
							break innerLoop;
						}
			}
		}

	}

}
