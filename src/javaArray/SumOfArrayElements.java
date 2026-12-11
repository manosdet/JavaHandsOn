package javaArray;

public class SumOfArrayElements {

	public static void main(String[] args) {
		int[] arr = {10, 25, 5, 40, 15};
		int sumOfElemsnts =0;
		for(int num :arr) {
			 sumOfElemsnts = sumOfElemsnts + num;
		}
		
		System.out.println(sumOfElemsnts);

	}

}
