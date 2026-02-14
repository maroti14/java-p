package all_practics;

public class Pattern {
	
	void Add() {
		for(int r=1;r<=5;r++) {
			for(char c='A';c<='E';c++) {
				System.out.print(" "+c);
			}
			System.out.println();
		}
	}
	
	void A54321() {
		for (int r=1;r<=5;r++) {
			for(int c= 5;c>=1;c--) {
				System.out.print(" "+c);
			}
			System.out.println();
		}
	}
	
	void Char2() {
		for(int r=1;r<=5;r++) {
			for(char c= 'E';c>='A';c--) {
				System.out.print(" "+c);
			}
			System.out.println();
		}
	}
	
	void Even() {
		for(int r=1;r<=5;r++) {
			for(int c=1;c<=10;c++) {
				if(c%2==0)
					System.out.print(" "+c);
			}
			System.out.println();
		}
	}
	
	void Odd() {
		for(int r=1;r<=5;r++) {
			for(int c=1;c<=10;c++) {
				if(c%2!=0)
					System.out.print(" "+c);
			}
			System.out.println();
		}
	}
		
		void OddHash() {
			for(int r=1;r<=5;r++) {
				for(int c=1;c<=5;c++) {
					if(c%2!=0)
						System.out.print("#"+" ");
					else
						System.out.print("@"+" ");
					
				}
				System.out.println();
			}
		}
		
		void Oddh() {
			for(int r=1;r<=5;r++) {
				for(int c=1;c<=5;c++) {
					if(r%3==0)
						System.out.print("#"+" ");
					else
						System.out.print("*"+" ");
				}
				System.out.println();
			}
		}
	
	public static void main(String[] args) {
		Pattern a1 =new Pattern();
//		a1.Add();
//		a1.A54321();
//		a1.Char2();
//		a1.Even();
//		a1.Odd();
//		a1.OddHash();
		a1.Oddh();
	}

}
