package com.wisssin.prefixsum;

/**
 * Given an array and Q queries, each query (L, R),
 * find the sum of elements from index L to R.
 *
 * Brute force: O(Q * N)
 * Prefix sum: O(N) build + O(1) per query
 */
public class PrefixSumRangeQuery {

    private final int[] pf;

    public PrefixSumRangeQuery(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty");
        }
        pf = new int[arr.length];
        pf[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            pf[i] = pf[i - 1] + arr[i];
        }
    }

    /**
     * Returns sum of elements from index L to R (inclusive).
     * Formula: if L == 0 then pf[R], else pf[R] - pf[L - 1]
     */
    public int rangeSum(int L, int R) {
        if (L < 0 || R >= pf.length || L > R) {
            throw new IllegalArgumentException("Invalid range: L=" + L + ", R=" + R);
        }
        if (L == 0) {
            return pf[R];
        }
        return pf[R] - pf[L - 1];
    }

    public static void main(String[] args) {
        int[] arr = {-3, 6, 2, 4, 5, 2, 8, -1, 3, 1};
        PrefixSumRangeQuery ps = new PrefixSumRangeQuery(arr);

        int[][] queries = {{1, 3}, {2, 7}, {4, 8}, {0, 9}, {7, 7}};
        for (int[] q : queries) {
            System.out.println("Sum [" + q[0] + ", " + q[1] + "] = " + ps.rangeSum(q[0], q[1]));
        }
        // Expected: 12, 12, 9, 14 (wait let me check)
        // arr: -3, 6, 2, 4, 5, 2, 8, -1, 3, 1
        // [1,3] = 6+2+4 = 12
        // [2,7] = 2+4+5+2+8+(-1) = 20... let me recalc from PDF
        // PDF says: 1-3:12, 2-7:12(?), wait the PDF shows different queries
        // Let's just print the results
    }
}
