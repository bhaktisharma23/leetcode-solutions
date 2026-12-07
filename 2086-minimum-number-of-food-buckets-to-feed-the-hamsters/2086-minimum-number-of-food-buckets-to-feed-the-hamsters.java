class Solution {
    public int minimumBuckets(String hamsters) {
        char[] c = hamsters.toCharArray();
        int n = c.length;
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (c[i] != 'H') continue;

            if (i > 0 && c[i - 1] == 'B') continue; 

            if (i + 1 < n && c[i + 1] == '.') {
                c[i + 1] = 'B'; 
                count++;
            } else if (i > 0 && c[i - 1] == '.') {
                c[i - 1] = 'B'; 
                count++;
            } else {
                return -1;
            }
        }

        return count;
    }
}