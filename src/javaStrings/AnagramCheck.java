package javaStrings;


import java.util.Arrays;

//Asked in Deloitte
public class AnagramCheck {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(isStringsAnagram("listen", "slient"));
	}
	
	public static Boolean isStringsAnagram(String str1, String str2) {
		
		if(str1.length() != str2.length()) {
		return false;
		}
		
		char [] arr1 = str1.toCharArray();
		char [] arr2 = str2.toCharArray();
		
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		
		 if (Arrays.equals(arr1, arr2)) {
			 return true;
	        } else {
	        	return false;
	        }
		
		
	}

}
