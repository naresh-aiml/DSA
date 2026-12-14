class Solution {
    public int lengthOfLIS(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }
        int arr2[] = new int[set.size()];
        int i = 0;
        for (int num : set) {
            arr2[i] = num;
            i++;
        }
        Arrays.sort(arr2);
        return lcs(nums, arr2);
    }
    public int lcs(int[] arr1, int[] arr2) {
        int n = arr1.length;
        int m = arr2.length;
        int[][] dp = new int[n + 1][m + 1];
        for (int j = 1; j <= n; j++) {
            for (int k = 1; k <= m; k++) {
                if (arr1[j - 1] == arr2[k - 1]) {
                    dp[j][k] = 1 + dp[j - 1][k - 1];
                } else {
                    dp[j][k] = Math.max(dp[j - 1][k], dp[j][k - 1]);
                }
            }
        }
        return dp[n][m];
    }
}