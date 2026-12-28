
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n, i + v + 1);

                diff[left]++;
                diff[right]--;
            }
        }

        diff[n]++;

        int isLit = 0;
        int len = 0;
        int ans = 0;

        for (int i = 0; i <= n; i++) {
            isLit += diff[i];

            if (isLit > 0) {
                ans += (len + 2) / 3;
                len = 0;
            } else {
                len++;
            }
        }

        return ans;
    }
}
