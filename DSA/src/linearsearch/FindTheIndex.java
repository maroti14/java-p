package linearsearch;

public class FindTheIndex {
	
	public static void main(String[] args) {
		int[]arr= {12,45,78,96,32,14,52,20};
		int target = 96;
		
		System.out.println(findTheElement(arr, target));
		
	}
	
	static int findTheElement(int[]arr,int target) {
		if(arr.length==0) {
			return -1;
		}
		
		for(int i=0;i<arr.length;i++) {
			int index = arr[i];
			if(index==target) {
				return i;
			}
		}
		return -1;
	}

}
