package practics;

public class SearchString {

	public static void main(String[] args) {
		String name = "Maroti";
		char target ='k';
		
		System.out.println(searchString(name, target));
	}
	
	static boolean searchString(String name,char target) {
		if(name.length()==0) {
			return false;
		}
		
		for(int i=0;i<name.length();i++) {
			if(target==name.charAt(i)) {
				return true;
			}
		}
		return false;
	}
	
}
