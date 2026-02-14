package pattern_01;

public class Pattern_02 {
	void maroti(int n) {
		for(int a=1;a<=n;a++) {
			for(int b=1;b<=n-a+1;b++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
	}

}
