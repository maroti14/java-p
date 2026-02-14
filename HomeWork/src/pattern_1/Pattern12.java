package pattern_1;

public class Pattern12 {
	
	
	public void charAbcde() {
		for(int r=1;r<=5;r++) {
			for(char c='A';c<='E';c++) {
				System.out.print(" "+c);
			}
			System.out.println();
		}
	}
	
	public void numRev() {
		for(int r=1;r<=5;r++) {
			for(int c=5;c>=1;c--) {
				System.out.print(" "+c);
			}
			System.out.println();
		}
	}
	
	void revAbcd() {
		for(int r=1;r<=5;r++) {
			for(char c='E';c>='A';c--) {
				System.out.print(" "+c);
			}
			System.out.println();
		}
	}
	
	void evenNum() {
		for(int r=1;r<=5;r++) {
			for(int c=1;c<=10;c++) {
				if(c%2==0)
					System.out.print(" "+c);
			}
			System.out.println();
		}
	}
	
	void oddNum() {
		for(int r=1;r<=5;r++) {
			for(int c=1;c<=10;c++) {
				if(c%2!=0)
					System.out.print(" "+c);
			}
			System.out.println();
		}
	}
	void evenHash() {
		for(int r=1;r<=5;r++) {
			for(int c=1;c<=5;c++) {
				if(c%2==0)
					System.out.print(" "+"@");
				else
					System.out.print(" "+"#");
			}
			System.out.println();
		}
	}
	void hash() {
		for(int r=1;r<=5;r++) {
			for(int c=1;c<=5;c++) {
				if(c==3)
					System.out.print(" "+"#");
				else
					System.out.print(" "+"*");
			}
			System.out.println();
		}
	}
	
	
	public static void main(String[] args) {
		Pattern12 pattern12 = new Pattern12();
//		pattern12.charAbcde();
//		pattern12.numRev();
//		pattern12.revAbcd();
//		pattern12.evenNum();
//		pattern12.oddNum();
//		pattern12.evenHash();
		pattern12.hash();
	}

}
