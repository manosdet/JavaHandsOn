package javaArray;
//Find the smallest element in an array
public class SmallestElement {

	public static void main(String[] args) {
		int[] arr = {20,11,4,56,9,10,62};
		int smallest = Integer.MAX_VALUE;
		
		for(int i :arr) {
			
			if(i<smallest) {
				
				smallest = i;
			}
		}
		System.out.println("Smallest Element:" + smallest);

	}

}
