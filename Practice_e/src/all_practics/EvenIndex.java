package all_practics;

import java.util.Scanner;

public class EvenIndex {
	
	int a[]=new int [5];
	
	void acceptVal() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	void Show() {
		for (int i = 0; i < a.length; i++) {
			if(a[i]%2!=0)
				System.out.println("index -- >  "+i+  "   Element"+   a[i]);
//				System.out.println(i);
			
		}
	}
	
	public static void main(String[] args) {
		EvenIndex a1 = new EvenIndex();
		a1.acceptVal();
		a1.Show();

	}

}
