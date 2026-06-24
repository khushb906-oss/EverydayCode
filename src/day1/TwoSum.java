package day1;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
	public static void main(String[] args) {
		int num[]= {2,7,11,15};
		int target=9;
		int arr[]=new int[2];
		HashMap<Integer, Integer> map=new HashMap<Integer, Integer>();
		
		
		
		for(int j=0;j<num.length;j++) {
			int remaning=target-num[j];
			if(map.containsKey(remaning)) {
				System.out.println(Arrays.toString(new int[] {map.get(remaning),j}));
				
			}
			map.put(num[j], j);
		}
		
	}

}
