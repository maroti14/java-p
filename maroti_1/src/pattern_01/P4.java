package pattern_01;

public class P4 {
	public void pattt(int n) {
		
		for (int r=1;r<=n;r++) {
			
			for(int s=1;s<=-r-1;s++) {
				System.out.print(" ");
			}
			for(int c=1;c<=n-r+1;c++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
