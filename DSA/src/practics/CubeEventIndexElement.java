package practics;

import java.util.Scanner;

public class CubeEventIndexElement {
	
	int a[]= new int [6];
	
	public   void acceptNo() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("ENter No");
		for(int i =0;i<a.length;i++) {
			a[i]=scanner.nextInt();
		}
	}
	
	public void show() {
		for(int j=0;j<a.length;j++) {
			if(j%2==0) {
				int b = a[j]*a[j]*a[j];
//				int b = j*j*j;
				System.out.println("index: "+j+" Element : "
						+b);
			}
		}
	}
	
	public static void main(String[] args) {
		CubeEventIndexElement cubeEventIndexElement=
				new CubeEventIndexElement();
		
		cubeEventIndexElement.acceptNo();
		cubeEventIndexElement.show();
	}

}
