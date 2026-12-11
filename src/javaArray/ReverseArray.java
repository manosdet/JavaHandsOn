package javaArray;
//Reverse an array
public class ReverseArray {

	public static void main(String[] args) {
    int[] arr = {23,45,65,78,97,32,12,3};
    
    int temp = arr[0];
    int left =0;
    int right = arr.length-1;
    
    while(left<right) {
    	temp = arr[left];
    	arr[left] = arr[right];
    	arr[right] = temp;
    	left++;
    	right--;
    	
    }
    
    for(int num : arr) {
    	System.out.print(num +" ");
    }
    

	}

}
