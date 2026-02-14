package practics;

import java.util.Arrays;

public class Find2DIndex {
	
	public static void main(String[] args) {
		int[][]arr={
				{12,45,78,69},
				{55,66},
				{55,44,55},
				{99,22,32,74,66}
		};
		int target=74;
		
		int [] ans = find2D(arr, target);
		System.out.println(Arrays.toString(ans));
	}
	
	
	
	
	static int[] find2D(int[][]arr,int target) {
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
