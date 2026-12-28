
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int count = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            count += diff[i];

            if (count == 0) {
                ans++;

                int bulb = Math.min(n - 1, i + 1);
                int r = Math.min(n - 1, bulb + 1);

                // Start coverage immediately at current position
                count++;

                // End coverage after r
                diff[r + 1]--;
            }
        }

        return ans;
    }
}
