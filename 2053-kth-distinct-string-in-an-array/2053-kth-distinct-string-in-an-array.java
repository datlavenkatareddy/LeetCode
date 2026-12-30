class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Boolean> isDistinct = new HashMap<>();

        for (String s : arr) {
            if (!isDistinct.containsKey(s)) {
                isDistinct.put(s, true);   // seen once -> distinct
            } else {
                isDistinct.put(s, false);  // seen > 1 time -> not distinct
            }
        }

        for (String s : arr) {
            if (isDistinct.get(s)) {
                k--;
                if (k == 0) {
                    return s;
                }
            }
        }

        return "";
    }
}