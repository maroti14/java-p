package practicsAll_JAVA;

public class Odd_Index_Element {
	
	int a[]= {1,13,3,4,5,6,7,55,9};
	
	void Show() {
		for(int i=0;i<a.length;i++) {
			if(i%2!=0&&a[i]%2!=0) {
				System.out.println("[ Index - > "+i+"]"+"  [ Element -> "+a[i]+" ]");
			}
		}
	}
	
	public static void main(String[] args) {
		Odd_Index_Element a=new Odd_Index_Element();
		a.Show();
	}

}
