package practics;

public class MaxNumber {
	
	public static void main(String[] args) {
		int[]arr= {4,1,5,5,7,96,8};
		System.out.println(MaxNumber.findMaxNumber(arr));
	}
	
	static int findMaxNumber(int arr[]) {
		int maxValue = arr[0];
		for (int i=0;i<arr.length;i++) {
			if(arr[i]>maxValue) {
				maxValue=arr[i];
			}
			
		}
		return maxValue;
	}

}
