package day2;

public class LongestCommonPrefix {
	public static void main(String[] args) {
		// String[] strs= {"dog","racecar","car"};
		 //String[] strs= { "flower","flow","flight"};
		String[] strs = { "abs", "abs", "abs" };
		String answer = longestPrefix(strs);
		System.out.println(answer);
	}

	private static String longestPrefix(String[] strs) {
		if(strs==null ||strs.length==0) {
			return "";
		}
		
		
		for(int i=0;i<strs[0].length();i++) {
			char c=strs[0].charAt(i);
			
			for(int j=1;j<strs.length;j++) {
				if(i>=strs[j].length() ||strs[j].charAt(i)!=c) {
					return strs[0].substring(0,i);
				}
			}
			
		}

		
		return strs[0];

	}
}