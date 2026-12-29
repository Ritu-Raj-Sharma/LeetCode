package model;
import java.util.HashMap;

public class twoSum {
	public static void main(String args[]) {
		int[] arr = {3,6,9,4,8,2};
		int target = 6;
		HashMap<Integer, Integer> indexMap = new HashMap<Integer, Integer>();
		
		for(int i = 0; i < arr.length; i++) {
			int complement = target - arr[i];
			if(indexMap.containsKey(complement)) {
				System.out.println(indexMap.get(complement) + ", " + i);
				break;
			}
			else {
				indexMap.put(arr[i], i);
			}
		}
	}
}
