class Solution {
    public String minWindow(String s, String t) {
        Map<Character, Integer> map = new HashMap<>();
        int x = s.length();
        int y = t.length();

        for (char c : t.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        int left = 0;
        int remaining = y;
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < x; right++) {
            char ch = s.charAt(right);

            if (map.containsKey(ch)) {
                if (map.get(ch) > 0)
                    remaining--;

                map.put(ch, map.get(ch) - 1);
            }

            while (remaining == 0) {
                int len = right - left + 1;

                if (len < minLen) {
                    minLen = len;
                    start = left;
                }

                char removed = s.charAt(left);

                if (map.containsKey(removed)) {
                    map.put(removed, map.get(removed) + 1);

                    if (map.get(removed) > 0)
                        remaining++;
                }

                left++;
            }
        }

        return minLen == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + minLen);
    }
}