package pattern_revision;

public class Chartype {
	void add() {
		
		for(int  r=1;r<=5;r++) {
			for(char c='A';c<='E';c++) {
				if(c%2!=0) {
					System.out.print(" "+c);
				}else {
					System.out.print(" "+r);
				}
				
				
			}
			System.out.println();
			
			
		}
		
	}
	public static void main(String[] args) {
		Chartype a1=new Chartype();
		a1.add();
	}

}
