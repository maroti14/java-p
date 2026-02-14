package pattern_revision;

public class Hash {
	void pattern() {
		for(int r=1;r<=5;r++) {
			for(int c=1;c<=5;c++) {
				if(c%2==0) {
					System.out.print("@");
				}else {
					System.out.print("#");
				}
			}	
			System.out.println();
		}
		
	}
	public static void main(String[] args) {
	
		
		
	}

}
