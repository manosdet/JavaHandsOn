package javaintprep;

import java.util.Arrays;

public class ShiftZeroToRight {
	
	private static int[] shiftZeroToRight(int [] a) {
		
		if(a.length ==1) {
			return a;
		}
		
		int newArray[]= new int[a.length];
		int count = 0;
		for(int number :a) {
			if(number != 0) {
				newArray[count] =  number;
				count++;
			}
		}
		return newArray;
		
	}
	public static void shiftZeroToRight() {
	    int arr1[] = {2, 3, 5, 0, 0, 1, 3, 7, 0};

	    int left = 0;
	    int right = arr1.length - 1;

	    while (left < right) {
	        if (arr1[left] != 0) {
	            left++; // Non-Zero is already on the right, move forward
	        } else if (arr1[right] == 0) {
	            right--; // Zero is already on the right, move backward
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

	public static void main(String [] args) {
		
		int[] i = new int[] {1,2,4,0,3,0,4,0,0,0};
		int[] p = new int[] {0,1,0,3,12};
		
		shiftZeroToRight();
	System.out.println(Arrays.toString(	shiftZeroToRight(i)));
		Arrays.sort(i);
	}
}
