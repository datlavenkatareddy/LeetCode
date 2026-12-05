class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (sb.length() > 0) {
                char top = sb.charAt(sb.length() - 1);
                int diff = Math.abs(c - top);
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(sb.length() - 1);
                    continue;
                }
            }
            sb.append(c);
        }
        
        return sb.toString();
    }
}