class Solution {
    public int minimumDifference(int[] nums) {
        int n = nums.length / 2;
        long total = 0;
        for (int x : nums) total += x;

        List<List<Integer>> left = new ArrayList<>();
        List<List<Integer>> right = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            left.add(new ArrayList<>());
            right.add(new ArrayList<>());
        }

        for (int mask = 0; mask < (1 << n); mask++) {
            int count = Integer.bitCount(mask);
            int sumL = 0, sumR = 0;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    sumL += nums[i];
                    sumR += nums[n + i];
                }
            }
            left.get(count).add(sumL);
            right.get(count).add(sumR);
        }

        for (List<Integer> list : right) Collections.sort(list);

        long best = Long.MAX_VALUE;
        for (int k = 0; k <= n; k++) {
            List<Integer> L = left.get(k);
            List<Integer> R = right.get(n - k);

            for (int l : L) {
                int lo = 0, hi = R.size();
                while (lo < hi) {
                    int mid = lo + (hi - lo) / 2;
                    if (2L * ((long) l + R.get(mid)) >= total) hi = mid;
                    else lo = mid + 1;
                }
                if (lo < R.size()) {
                    long s = (long) l + R.get(lo);
                    best = Math.min(best, Math.abs(total - 2 * s));
                }
                if (lo > 0) {
                    long s = (long) l + R.get(lo - 1);
                    best = Math.min(best, Math.abs(total - 2 * s));
                }
            }
        }
        return (int) best;
    }
}