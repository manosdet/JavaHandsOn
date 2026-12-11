package javaArray;

import java.util.Arrays;

public class CopyArray {

	public static void main(String[] args) {
		int[] source = {10, 25, 5, 40, 15,17,27};
		int[] destination= new int[source.length];
		
		for (int i = 0; i < source.length; i++) {
            destination[i] = source[i];
        }
        
        System.out.println(Arrays.toString(destination));

	}

}
