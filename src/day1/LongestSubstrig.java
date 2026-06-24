package day1;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class LongestSubstrig {
	public static void main(String[] args) {
		String s = "abcdabcdebb";
		// String s = null;

		int answer = longestString(s);

		System.out.println(answer);

	}

	private static int longestString(String s) {

		HashSet<Character> set = new HashSet();
		int left = 0;
		int maxLen = 0;

		for (int right = 0; right < s.length(); right++) {
			while (set.contains(s.charAt(right))) {
				set.remove(s.charAt(left));
				System.out.println("After removing "+set);
				left++;
			}

			set.add(s.charAt(right));
			System.out.println(set);
			maxLen = Math.max(maxLen, right - left + 1);
		}

		return maxLen;

	}
}
