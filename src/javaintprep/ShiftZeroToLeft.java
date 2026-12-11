package javaintprep;

import java.util.Arrays;

public class ShiftZeroToLeft {
	


	public static void main(String[] args) {
		
		int arr[] = {1,0,1,0,1,0,1,1,0,0};
		
		int count = 0;
		shiftZeroToLeft();
		for(int i=0; i<arr.length; i++) {
			if(arr[i] ==0) {
				count ++;
			}
		}
		
		for(int i =0; i<count; i++) {
			arr[i] = 0;
			System.out.println(Arrays.toString(arr));
		}
		
		for(int i= count ; i<arr.length;i++) {
			arr[i] =1;
		}
		
		System.out.println(Arrays.toString(arr));
		
 	}
	
	public static void shiftZeroToLeft() {
	    int arr1[] = {2, 3, 5, 0, 0, 1, 3, 7, 0};

	    int left = 0;
	    int right = arr1.length - 1;

	    while (left < right) {
	        if (arr1[left] == 0) {
	            left++; // Zero is already on the left, move forward
	        } else if (arr1[right] != 0) {
	            right--; // Non-zero is already on the right, move backward
	        } else {
	            // arr1[left] != 0 && arr1[right] == 0 -> Swap them
	            int temp = arr1[right];
	            arr1[right] = arr1[left];
	            arr1[left] = temp;
	            left++;
	            right--;
	        }
	    }

	    System.out.println(Arrays.toString(arr1));
	    // Output: [0, 0, 0, 5, 3, 1, 3, 7, 2]
	}


}
