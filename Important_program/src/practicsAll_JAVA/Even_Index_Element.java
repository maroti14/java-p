package practicsAll_JAVA;

public class Even_Index_Element {
	
	int a[]= {22,2,3,4,78,6,88,8,9};
	
	void Show() {
		for(int i=0;i<a.length;i++) {
			if(i%2==0&&a[i]%2==0) {
				System.out.println("[ Index - > "+i+"]"+"  [ Element -> "+a[i]+" ]");
			}
		}
	}
	
	public static void main(String[] args) {
		Even_Index_Element s=new Even_Index_Element();
		s.Show();
	}

}
