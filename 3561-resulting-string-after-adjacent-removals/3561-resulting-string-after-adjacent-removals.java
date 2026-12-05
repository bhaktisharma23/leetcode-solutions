class Solution {
    public String resultingString(String s) {
         StringBuilder sb = new StringBuilder(); 

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int n = sb.length();

            if (n > 0) {
                int diff = Math.abs(sb.charAt(n - 1) - c);
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(n - 1); 
                    continue;
                }
            }
            sb.append(c); 
        }

        return sb.toString();
    }
}