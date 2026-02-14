package array;

public class Pattern {
	
	void pat() {
		for(int r=1;r<=5;r--) {
			for(char c='A';c<='E';c++) {
				System.out.println(r);
			}
		}
	}
	public static void main(String[] args) {
		Pattern p=new Pattern();
		p.pat();
	}

}
