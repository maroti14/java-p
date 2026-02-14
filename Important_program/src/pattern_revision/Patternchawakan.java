package pattern_revision;

public class Patternchawakan {
	void add() {
		for(int r=1;r<=5;r++) {
			for(int c=1;c<=5;c++) {
				if(c==1) {
					System.out.print(" "+"#");
				}
				else if(r==1) {
					System.out.print(" "+"#");
				}
				else if(c==5) {
					System.out.print(" "+"#"); 
				}
				else if(r==5) {
					System.out.print(" "+"#"); 
				}
				else {
					System.out.print(" "+"*");
				}
			}
			System.out.println();
			
		}
	}
	public static void main(String[] args) {
		Patternchawakan a1=new Patternchawakan();
		a1.add();
	}

}
