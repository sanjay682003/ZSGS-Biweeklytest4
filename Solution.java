package test;

public class Solution {
	

	    public static int maxProduct(String[] words) {
	        int max = 0;

	        for (int i = 0; i < words.length; i++) {
	            for (int j = i + 1; j < words.length; j++) {

	                if (!hasCommon(words[i], words[j])) {
	                    int product = words[i].length() * words[j].length();
	                    max = Math.max(max, product);
	                }
	            }
	        }

	        return max;
	    }

	    public static boolean hasCommon(String a, String b) {

	        for (char c : a.toCharArray()) {
	            if (b.indexOf(c) != -1) {
	                return true;
	            }
	        }

	        return false;
	    }

	    public static void main(String[] args) {

	        String[] words = {"abcw","baz","foo","bar","abcdef"};

	        int result = maxProduct(words);

	        System.out.println("Maximum product: " + result);
	    }
	

}
