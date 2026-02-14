package homework;

public class Primenumber100 {
	
	int count=0;
	void prim() {
		for(int a=1;a<=100;a++) {
			if(a%a==0)
				count++;
		}
		if(count==2) {
			System.out.println("prime");
		}else {
			System.out.println("not");
		}
	}
	
	public static void main(String[] args) {
		Primenumber100 a1=new Primenumber100();
		a1.prim();
	}

}
