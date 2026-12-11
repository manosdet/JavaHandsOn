package javaArray;

public class CountLengthWithoutLength {
//Find the length of an array without using length property
	public static void main(String[] args) {
		int[] arr = {10, 25, 5, 40, 15};
		int count=0;
		for(int num :arr) {
			count++;
		}
		System.out.println(count);

	}

}
