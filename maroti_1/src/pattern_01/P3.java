package pattern_01;

public class P3 {
	void patt(int n) {
		for(int r=1;r<=n;r++) {
			
			
			for(int s=1;s<=r-1;s++) {
				System.out.print(" ");
			
			}
			
			for(int c=1;c<=n-r+1;c++) {
				System.out.print("+");
				
			}System.out.println();
		}
	}
}

