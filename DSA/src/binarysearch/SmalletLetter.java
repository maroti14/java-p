package binarysearch;

public class SmalletLetter {
	public static void main(String[] args) {
		
		char arr[] = {'a','b','c','d','e','f','g'};
		
		char target = 'd';
		
		System.out.println(findGreatestLetter(arr, target));
		
	}
		
		
		static char findGreatestLetter(char[] letters,char target) {
			int start =0;
		     int end = letters.length -1;
			
			while(start<=end) {
				int mid = start + (end-start)/2;
				
				if(target == letters[mid]) {
					start = mid + 1;
				}else if(target < letters[mid]) {
					end = mid -1;
				}
			}
		
		
		return letters[start % letters.length];
		
		
	}
}
