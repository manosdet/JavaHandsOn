package javaStrings;

import java.util.HashMap;
import java.util.Map;

public class DuplicateCharacterInStringsAndCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		countDuplicateCharacter("runrunfast");

	}
	
	public static void countDuplicateCharacter(String  str) {
		if(str == null || str.isEmpty()) return;
		
		Map<Character,Integer> freqMap = new HashMap<>();
		// 1. Count frequency of each character
		for(char ch: str.toCharArray()) {
			freqMap.put(ch , freqMap.getOrDefault(ch, 0) + 1);
		}
		
		 // 2. Print characters with count > 1
		
		for(Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
			if(entry.getValue() > 1) {
				System.out.println(entry.getKey() + " : " + entry.getValue());
			}
		}
		
	}

}
