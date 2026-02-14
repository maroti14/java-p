package all_practics;

public class A1to100 {
	
	void Add() {
		int i=1;
		while(i<=20) {
			System.out.println(i);
			i++;
		}
	}
	
	void Even() {
		int i=1;
		while(i<=50) {
			if(i%2==0)
				System.out.println(i);
			i++;
		}
	}
	
	public static void main(String[] args) {
		
		A1to100 a1= new A1to100();
//		a1.Add();
		a1.Even();
		
	}

}
