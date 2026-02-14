package examQuestion;

public class PrimeCheck {
	
	static int a=2;
	static int count=0;
;	public static void Checkprime() {
		for(int i=1;i<=a;i++) {
			if(a%i==0)
				count++;
		}
		if(count==2)
			System.out.println("primr");
		else
			System.out.println("not");
	}

public static void main(String[] args) {
	
	PrimeCheck p1=new PrimeCheck();
	p1.Checkprime();
}

}
