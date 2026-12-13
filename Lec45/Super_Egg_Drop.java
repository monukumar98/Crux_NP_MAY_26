package Lec45;

public class Super_Egg_Drop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int k = 2;
		int n = 6;
		int[][] dp = new int[k + 1][n + 1];
		System.out.println(Egg_Drop(k, n, dp));
	}

	public static int Egg_Drop(int k, int n, int[][] dp) {
		if (k == 1 || n == 1 || n == 0) {
			return n;
		}
		if (dp[k][n] != 0) {
			return dp[k][n];
		}
		int ans = Integer.MAX_VALUE;
		int lo = 1;
		int hi = n;
		while (lo <= hi) {
//		for (int f = 1; f <= n; f++) {
			int mid = (lo + hi) / 2;
			int b = Egg_Drop(k - 1, mid - 1, dp);
			int ub = Egg_Drop(k, n - mid, dp);
			int t = Math.max(b, ub) + 1;
			ans = Math.min(ans, t);
			if(b<ub) {
				lo=mid+1;
			}
			else {
				hi=mid-1;
			}
		}
		return dp[k][n] = ans;
	}

	public static int Egg_Drop1(int k, int n, int[][] dp) {
		if (k == 1 || n == 1 || n == 0) {
			return n;
		}
		if (dp[k][n] != 0) {
			return dp[k][n];
		}
		int ans = Integer.MAX_VALUE;
		for (int f = 1; f <= n; f++) {
			int b = Egg_Drop1(k - 1, f - 1, dp);
			int ub = Egg_Drop1(k, n - f, dp);
			int t = Math.max(b, ub) + 1;
			ans = Math.min(ans, t);
		}
		return dp[k][n] = ans;
	}

}
