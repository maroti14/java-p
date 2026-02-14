package practics;

public class SearchInRange {
	
	public static void main(String[] args) {
		
		int[]arr= {45,77,99,663,22,33,7,8,9,4,5,6};
		int target = 663;
		
		System.out.println(searchInRange(arr, target, 4, 8));
		
	}
	
	static int searchInRange(int[]arr,int target,int start,int end) {
		if(arr.length==0) {
			return -1;
		}
		
		for(int i=0;i<arr.length;i++) {
			int elemnt = arr[i];
			
			if(elemnt==target) {
				return i;
			}
		}
		return -1;
	}

}
