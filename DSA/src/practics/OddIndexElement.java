package practics;

import java.util.Scanner;

public class OddIndexElement {
	
	public static void main(String[] args) {
		int a[]= new int[6];
		OddIndexElement.accept(a);
		OddIndexElement.show(a);
		
	}
	
   public static void accept(int [] num) {
	   Scanner sc = new Scanner(System.in);
	   System.out.println("Enter No");
	   for(int i =0;i<num.length;i++) {
		  num[i]= sc.nextInt(); 
	   }
   }
   
   public static void show(int [] num) {
	   for(int j =0;j<num.length;j++) {
		   if(j%2!=0) {
			   System.out.println("index : "+j+" element : "+num[j]);
		   }
	   }
   }

}
