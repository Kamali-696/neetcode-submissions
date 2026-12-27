class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int x = s1.length();
        int y = s2.length();

        int[] need = new int[26];
        int[] exact = new int[26];

        for(int i=0;i<x;i++){
            char c = s1.charAt(i);
            exact[c-'a']++;
        }

        int left = 0;
        //int right = 0;

        for(int right = 0;right<y;right++){
            need[s2.charAt(right)-'a']++;

            while(right-left+1>x){
                need[s2.charAt(left)-'a']--;
                left++;
            }

            if(right-left+1 == x && Arrays.equals(need,exact)){
                return true;
            }
        }

        return false;
    }
}
