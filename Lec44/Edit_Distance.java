package Lec44;

import java.util.Arrays;

public class Edit_Distance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String word1 = "food";
		String word2 = "money";
		int[][] dp = new int[word1.length()][word2.length()];
		for (int[] a : dp) {
			Arrays.fill(a, -1);
		}
		System.out.println(min_ops(word1, word2, 0, 0, dp));
	}

	public static int min_ops(String word1, String word2, int i, int j, int[][] dp) {
		if (i == word1.length()) {
			return word2.length() - j;
		}
		if (j == word2.length()) {
			return word1.length() - i;
		}
		if (dp[i][j] != -1) {
			return dp[i][j];
		}
		int ans = 0;
		if (word1.charAt(i) == word2.charAt(j)) {
			ans = min_ops(word1, word2, i + 1, j + 1, dp);
		} else {
			int D = min_ops(word1, word2, i + 1, j, dp);
			int R = min_ops(word1, word2, i + 1, j + 1, dp);
			int I = min_ops(word1, word2, i, j + 1, dp);
			ans = Math.min(R, Math.min(I, D)) + 1;
		}
		return dp[i][j] = ans;

	}

}
