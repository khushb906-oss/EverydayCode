package day3;

public class MaximumSumSubarray {

	public static void main(String[] args) {
		int[] arr = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
		subArray(arr);
		int currentSum = arr[0];
		int maxSum = arr[0];

		for (int i = 1; i < arr.length; i++) {
			currentSum = Math.max(arr[i], currentSum + arr[i]);
			maxSum = Math.max(maxSum, currentSum);
		}

		//System.out.println(maxSum);

	}

	private static void subArray(int[] arr) {
		int currentSum=0;
		int maxSum=0;
		int tempStart=0;
		int start=0;
		int end=0;
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>currentSum+arr[i]) {
				currentSum=arr[i];
				tempStart=i;
			}else {
				currentSum+=arr[i];
			}
			
			if(currentSum>maxSum) {
				maxSum=currentSum;
				start=tempStart;
				end=i;
			}
		}
		
		for(int i=start;i<=end;i++) {
			System.out.print(arr[i]+" ,");
		}

		
	}

}
