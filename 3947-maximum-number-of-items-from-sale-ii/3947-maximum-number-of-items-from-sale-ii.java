class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] cnt = new int[n + 1];
        int minPrice = Integer.MAX_VALUE;

        for (int[] it : items) {
            cnt[it[0]]++;
            minPrice = Math.min(minPrice, it[1]);
        }

        int[] mult = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            for (int k = f; k <= n; k += f) {
                mult[f] += cnt[k];
            }
        }

        List<int[]> doubles = new ArrayList<>();
        for (int[] it : items) {
            int gain = mult[it[0]] - 1;
            if (gain > 0 && (long) it[1] < 2L * minPrice) {
                doubles.add(new int[]{it[1], gain});
            }
        }
        doubles.sort((a, b) -> Integer.compare(a[0], b[0]));

        long left = budget;
        long ans = 0;
        for (int[] d : doubles) {
            long p = d[0], g = d[1];
            long q = Math.min(g, left / p);
            ans += 2 * q;
            left -= q * p;
            if (q < g) break;
        }

        ans += left / minPrice; 
        return (int) ans;
    }
}