package javaArray;

import java.lang.reflect.Array;

//Find the largest element in an array
public class LargestElement {

	public static void main(String[] args) {
		int [] arr = {1,3,5,7,8};
		
		int max  = arr[0];
		
		for(int i=0;i<=arr.length-1;i++) {
			
			if(arr[i]>max) {
				max = arr[i];
			}
		}
		
      System.out.println(max);
	}

}
