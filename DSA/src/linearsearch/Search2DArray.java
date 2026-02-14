package linearsearch;

import java.util.Arrays;

public class Search2DArray {
	
	public static void main(String[] args) {
		int[][]arr= {
				{12,3,2,4,5},
				{99,55,22},
				{88,99},
				{6,9,10,22},
		};
		
		int target = 55;
		
		int[] ans= search2DArray(arr, target);
		
		System.out.println(Arrays.toString(ans));
	}
	
	
	static int[] search2DArray(int[][]arr,int target) {
		for(int r=0;r<arr.length;r++) {
			for(int c=0;c<arr[r].length;c++) {
				if(arr[r][c]==target) {
					return new int[] {r,c};
				}
			}
		
		}
		return new int[] {-1,-1};
	}
	

}
