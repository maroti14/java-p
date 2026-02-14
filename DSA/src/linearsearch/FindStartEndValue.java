package linearsearch;

public class FindStartEndValue {
	
	public static void main(String[] args) {
		int arr[]= {14,25,36,21,47,85,96};
		int ans = findValueStartEnd(arr, 2, 6, 100);
		System.out.println(ans);
	}
	
	static int findValueStartEnd(int arr[],int start,int end,int target) {
		if(arr.length==0) {
			return -1;
		}
		for(int i=start;i<=end;i++) {
			int element=arr[i];
			if(element==target) {
				return element;
			}
		}
		return -1;
	}
	
	

}
