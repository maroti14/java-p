package practicsAll_JAVA;

public class Even_index {
	
	int a []={1,2,3,4,5,6,7,8,9};
	
	void Show() {
		for(int i=0;i<a.length;i++) {
			if(i%2==0)
				System.out.println(i);
		}
	}
	
	public static void main(String[] args) {
		Even_index e=new Even_index();
		e.Show();
	}

}
