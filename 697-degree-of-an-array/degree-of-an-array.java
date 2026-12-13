class Solution {
    public int findShortestSubArray(int[] nums) {
        int[] freq = new int[50000];
        int[] first = new int[50000];
        int[] last = new int[50000];

        int degree = 0;
        int ans = nums.length;

        for(int i = 0; i < nums.length; i++) {
            int x = nums[i];

            if(freq[x] == 0) {
                first[x] = i;
            }

            freq[x]++;
            last[x] = i;

            degree = Math.max(degree, freq[x]);
        }

        for(int i = 0; i < 50000; i++) {
            if(freq[i] == degree) {
                ans = Math.min(ans, last[i] - first[i] + 1);
            }
        }

        return ans;
    }
}