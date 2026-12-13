package Lec45;

public class Knapsack_Zero_One {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] wt = { 1, 2, 3, 2, 2 };
		int[] value = { 8, 4, 0, 5, 3 };
		int cap = 4;
		System.out.println(Knapsack(wt, value, cap, 0));

	}

	public static int Knapsack(int[] wt, int[] value, int cap, int idx) {
		if (cap == 0 || idx == wt.length) {
			return 0;
		}

		int inc = 0, exc = 0;
		if (cap >= wt[idx]) {
			inc = value[idx] + Knapsack(wt, value, cap, idx + 1);
		}
		exc = Knapsack(wt, value, cap, idx + 1);

		return Math.max(inc, exc);

	}

}
