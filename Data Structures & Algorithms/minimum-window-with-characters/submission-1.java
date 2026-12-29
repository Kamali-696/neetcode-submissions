class Solution {
    public String minWindow(String s, String t) {
        Map<Character,Integer> map = new HashMap<>();

        int left = 0;
        int rem = t.length();
        int start = 0;
        int minLen = Integer.MAX_VALUE;

        for(char c:t.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }

        for(int right=0;right<s.length();right++){
            char ch = s.charAt(right);

            if(map.containsKey(ch)){
                if(map.get(ch)>0) rem--;
                map.put(ch,map.get(ch)-1);
            }

            while(rem == 0){

                int len = right-left+1;

                if(minLen>len){
                    minLen = len;
                    start = left;
                }

                char remove = s.charAt(left);

                if(map.containsKey(remove)){
                    map.put(remove,map.get(remove)+1);

                    if(map.get(remove)>0){
                        rem++;
                    }
                }

                left++;
            }
        }

        return minLen == Integer.MAX_VALUE?"":s.substring(start,start+minLen);
    }
}
