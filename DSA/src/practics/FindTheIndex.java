package practics;

public class FindTheIndex {
	
	public static void main(String[] args) {
		int[]arr= {14,25,36,78,95,214,25,14};
		int target=95;
		
		System.out.println(findElement(arr, target));
	}
	
	static int findElement(int[]arr,int target) {
		if(arr.length==0) {
			return -1;
		}
		
		
		for(int i=0;i<arr.length;i++) {
			int element = arr[i];
			if(target==element) {
				return i;
			}
		}
		return -1;
	}

}
