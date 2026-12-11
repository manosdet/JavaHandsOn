package javaArray;
//Find the second-smallest element
public class SecondSmallest {

	public static void main(String[] args) {
		 int[] arr = {10, 20, 40, 40, 30, 20};

	        int secondSmallest = Integer.MAX_VALUE;
	        int smallest = Integer.MAX_VALUE;

	        for (int i = 0; i < arr.length; i++) {

	            if (arr[i] < smallest) {

	            	secondSmallest = smallest;
	                smallest = arr[i];

	            } else if (arr[i] < secondSmallest && arr[i] != smallest) {

	            	secondSmallest = arr[i];
	            }
	        }

	        if (secondSmallest == Integer.MAX_VALUE) {
	            System.out.println("Second largest does not exist");
	        } else {
	            System.out.println("Second largest: " + secondSmallest);
	        }
	    }

	}


