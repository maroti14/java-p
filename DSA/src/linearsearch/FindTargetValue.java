package linearsearch;

public class FindTargetValue {
	
	public static void main(String[] args) {
		int arr[]= {14,2,5,4,33,14,52,85};
		
		int ans= findTargetValue(arr, 33);
		System.out.println(ans);
	}
	
	public static int findTargetValue(int arr[],int target) {
		if(arr.length == 0) {
			return -1;
		}
		for(int i=0;i<arr.length;i++) {
			
			int element = arr[i];
			if(element==target) {
				return i;
			}
		}
		return -1;
	}

}
