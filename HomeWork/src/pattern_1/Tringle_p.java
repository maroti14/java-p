package pattern_1;

public class Tringle_p {
	
	void trin() {
		for(int r=4;r>=1;r--) {
			for(int c=1;c<=r;c++) {
				System.out.print(c);
			}
			System.out.println();
		}
		
	}
	public static void main(String[] args) {
		Tringle_p p1=new Tringle_p();
		p1.trin();
	}

}
