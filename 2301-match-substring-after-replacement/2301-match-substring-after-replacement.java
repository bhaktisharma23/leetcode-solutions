class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canReplace = new boolean[128][128];
        for (char[] m : mappings) {
            canReplace[m[0]][m[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i + m <= n; i++) {
            boolean ok = true;
            for (int j = 0; j < m; j++) {
                char a = sub.charAt(j);
                char b = s.charAt(i + j);
                if (a != b && !canReplace[a][b]) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                return true;
            }
        }

        return false;
    }
}