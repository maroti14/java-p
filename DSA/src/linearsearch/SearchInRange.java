package linearsearch;

public class SearchInRange {
	
	public static void main(String[] args) {
		int[]arr= {14,52,778,96,2,5,6,9,8,72};
		int target=2;
		System.out.println(searchInRange(arr, target, 3, 8));
	}
	
	static int searchInRange(int[]arr,int target,int start,int end) {
		if(arr.length==0) {
			return 1;
		}
		
		for(int i=start;i<=end;i++) {
			int element = arr[i];
			if(element==target) {
				return i;
			}
		}
		return -1;
	}

}
