package home_19_06;

public class Even_el {
	
	int a[]= {164,446,25225,3532,22,52,62,35,84,64,12};
	
	void even() {
		for(int i=0;i<a.length;i++) {
			if(i%2==0 && a[i]%2==0)
			{
				System.out.println(" Index [ "+i+" ] Value "+a[i]+" ");
				
			}
		}
	}
	public static void main(String[] args) {
		Even_el e1=new Even_el();
		e1.even();
	}
}
