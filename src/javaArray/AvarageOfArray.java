package javaArray;

public class AvarageOfArray {

	public static void main(String[] args) {
		int[] arr = {10, 25, 5, 40, 15};
		int sumOfElemsnts =0;
		int count =0;
		for(int num :arr) {
			 sumOfElemsnts = sumOfElemsnts + num;
			 count++;
		}
		
		System.out.println(sumOfElemsnts);
		
		float avarage = sumOfElemsnts/count;
		System.out.println(avarage);

	}

}
