class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map = new HashMap<>();

        for(String s : strs){
            int[] freq = new int[26];
            for(char c : s.toCharArray()){
                freq[c-'a']++;
            }
            String freqs = Arrays.toString(freq);
            map.putIfAbsent(freqs,new ArrayList<>());
            map.get(freqs).add(s);
        }

        return new ArrayList<>(map.values());
    }
}
