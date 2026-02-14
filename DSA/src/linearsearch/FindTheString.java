package linearsearch;

public class FindTheString {
	
	public static void main(String[] args) {
		String name="Maroti";
		
		char target ='p';
		
		System.out.println(findString(name, target));
	}
	
	
	static boolean findString(String name,char target) {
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
