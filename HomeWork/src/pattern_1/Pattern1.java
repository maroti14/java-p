package pattern_1;

public class Pattern1 {
	
	void chara() {
		for(int r=1;r<=5;r++) {
			for(char c='A';c<='E';c++) {					
				System.out.print(" "+c);
			}
			System.out.println();
		}
	}
	
	void numRev() {
		for(int r=1;r<=5;r++) {
			for(int c=5;c>=1;c--) {
				System.out.print(" "+c);
			}
			System.out.println();
		}
	}
	
	void charRev() {
		for(int r=1;r<=5;r++) {
			for(char c='E';c>='A';c--) {
				System.out.print(" "+c);
			}
			System.out.println();
		}
	}
	
	void Even() {
		for(int r=1;r<=5;r++) {
			for(int c=1;c<=10;c++) {
				if(c%2==0) {
					System.out.print(" "+c);
				}
			}
			System.out.println();
		}
	}
	
	void odd() {
		for(int r=1;r<=5;r++) {
			for(int c=1;c<=10;c++) {
				if(c%2!=0)
					System.out.print(" "+c);
			}
			System.out.println();
		}
	}
	
	void hashEven() {
		for(int r=1;r<=5;r++) {
			for(int c=1;c<=5;c++) {
				if(c%2==0) {
					System.out.print("@ ");
				}else {
					System.out.print("# ");
				}
			}
			System.out.println();
		}
	}
	
	void add() {
		for(int r=1;r<=5;r++) {
			for(int c=1;c<=5;c++) {
				if(c%3==0) {
					System.out.print("# ");
				}else {
					System.out.print("* ");
				}
			}
			System.out.println();
		}
	}
	
	void addRow() {
		for(int r=1;r<=5;r++) {
			for(int c=1;c<=5;c++) {
				if(r%3==0)
					System.out.print("# ");
				else
					System.out.print("* ");
			}
			System.out.println();
		}
	}
	
	void hard() {
		int n=5;
		for(int r=1;r<=n;r++) {
			for(int c=1;c<=n;c++) {
				if(c==n-(r-1)) {
					System.out.print("# ");
				}else {
					System.out.print("* ");
				}
			}
			System.out.println();
		}
	}
	
//	void hard() {
//		for(int r=1;r<=5;r++) {
//			for(int c=5;c>=1;c--){
//				if(c==r) {
//					System.out.print("#");
//				}else {
//					System.out.print("*");
//				}
//			}
//			System.out.println();
//		}
//	}
	
	void hard2() {
		int n=5;
		for(int r=5;r>=1;r--) {                                           //for(int r=1;r<=5;r++)
			for(int c=1;c<=5;c++) {
				if(c==r) {                                                //if(c==n-(r-1)); that conditon also work
					System.out.print("# ");
				}else {
					System.out.print("* ");
				}
			}
			System.out.println();
		}
	}
	
	void hardJoint() {
		int n=5;
		for(int r=1;r<=n;r++) {
			for(int c=1;c<=n;c++) {
				if(c==r) {
					System.out.print("# ");
				}else if(c==n-(r-1)) {
					System.out.print("# ");
				}else {
					System.out.print("* ");
				}
			}
			System.out.println();
		}
	}
	
	void BoxSpace() {
		for(int r=1;r<=5;r++) {
			for(int c=1;c<=5;c++) {
				if(c==1){
					System.out.print("# ");
				}
				else if(r==1) {
					System.out.print("# ");
				}
				else if(c==5) {
					System.out.print("# ");
				}
				else if(r==5) {
					System.out.print("# ");
				}
				
				else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
	
	void patternP() {
		for(int r=1;r<=5;r++) {
			for(int c=1;c<=4;c++) {
				if(c==1 || r==1 || r==3||(c==4 && r<=3)) {
					System.out.print(" *");
				}else {
					System.out.print("  ");
				}
				
			}
			System.out.println();
		}
	}
	
	void Add12() {
		for(int r=1;r<=3;r++) {
			for(int c=1;c<=r;c++) {
				System.out.print("*"+" ");
			}
			System.out.println();
		}
	}
	
	void A1() {
//		int c=4;
		for(int r=4;r>=1;r--) {
			for(int c=1;c<=r;c++) {
				System.out.print("*"+" ");
			}
			System.out.println();
		}
	}
	
	public static void main(String[] args) {
		Pattern1 p=new Pattern1();
//		p.chara();
//		p.numRev();
//		p.charRev();
//		p.Even();
//		p.odd();
//		p.hashEven();
//		p.add();
//		p.addRow();
//		p.hard();
//		p.hard2();
//		p.hardJoint();
		
//		p.BoxSpace();
//		p.patternP();
//		p.Add12();
		p.A1();
	}

}
