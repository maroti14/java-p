package pattern_;

public class A88 {
	void add() {
		for(int r=1;r<=4;r++) {
			for(int c=1;c<=4;c--) {
				System.out.print("8");
			}
		}
		System.out.println();
	}
	public static void main(String[] args) {
		A88 a1=new A88();
		a1.add();
	}

}
