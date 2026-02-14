package practics;

public class FindTargetValue {
	
	public static void main(String[] args) {
		
		int arr[]= {45,14,25,36,98,74};
//		int target = 14;
		
//		int ans = findTheTargetValue(arr,target);
//		int ans = findValueStartAndEnd(arr, 0, 2, target);
//		int ans = findMinNumber(arr);
//		int ans = findMaxNumber(arr);
		String name="Maroti";
		char target='k';
		
		System.out.println(findString(name, target));
	}
	
	
	static int findTheTargetValue(int arr[],int target) {
		
		if(arr.length==0) {
			return -1;
		}
		
		for(int i =0;i<arr.length;i++) {
			if(arr[i]==target) {
				return i ;
			}
		}
		return -1;
		
	}
	
	static int findValueStartAndEnd(int arr[],int start ,int end,int target) {
		if(arr.length==0) {
			return -1;
		}
		
		for(int i=start;i<=end;i++) {
			int element = arr[i];
			if(element == target) {
				return i;
			}
		}
		return -1;
	}
	
	static int findMinNumber(int arr[]) {

		int ans =arr[0];
		for(int i =0;i<arr.length;i++) {
			if(arr[i]<ans) {
				ans = arr[i];
				return i;
			}
		}
		return -1;
	}
	
	static int findMaxNumber(int arr[]) {
		int ans = arr[0];
		for(int i =0;i<arr.length;i++) {
			if(arr[i]>ans) {
				ans = arr[i];
				return i;
			}
		}
		return -1;
	}
	
	static boolean findString(String name,char target) {
		for(int i=0;i<name.length();i++) {
			if(name.charAt(i)==target) {
				return true;
			}
		}
		return false;
	}
	static char findString1(String name,char target) {
		for(int i=0;i<name.length();i++) {
			char findChar = name.charAt(i);
			
			if(findChar==target) {
				return findChar;
			}
		}
		return '\0';
	}
	
}
