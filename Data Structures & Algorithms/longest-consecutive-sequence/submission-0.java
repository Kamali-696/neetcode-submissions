class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int maxCount = 0;
        for(int num : nums){
            set.add(num);
        }

        for(int n : set){
            if(!set.contains(n-1)){
                int x = n;
                int count = 1;
                while(set.contains(x+1)){
                    x = x+1;
                    count += 1;
                }
                maxCount = Math.max(count,maxCount);
            }
        }

        return maxCount;
    }
}
