class Solution {
    public String frequencyString(String str){
        int[] freq = new int[26];
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<str.length();i++){
            freq[str.charAt(i)-'a']++;
        }

        for(int i=0;i<26;i++){
            sb.append((char)('a' + i));
            sb.append(freq[i]);
        }

        return new String(sb);

    }
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map = new HashMap<>();

        for(String str : strs){
            String fstr = frequencyString(str);

            if(map.containsKey(fstr)){
                map.get(fstr).add(str);
            }
            else{
                List<String> list = new ArrayList<>();
                list.add(str);
                map.put(fstr,list);
            }
        }

        return new ArrayList<>(map.values());
    }
}