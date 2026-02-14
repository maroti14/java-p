package practics;

import java.util.Arrays;

public class SwapIndex {
	
	public static void main(String[] args) {
	int arr[] = {14,45,7,1,25,96,1};	
	swapArray(arr, 1, 4);
	System.out.println(Arrays.toString(arr));
	
	}
	
	public static  void swapArray(int arr[],int index1,int index2) {
		int temp = arr[index1];
		arr[index1]=arr[index2];
		arr[index2]= temp;
	}

}
