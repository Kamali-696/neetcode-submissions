class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);
        for(int i=0;i<n;i++){
            if(i>0 && (nums[i]==nums[i-1])) continue;
            int start = i+1;
            int end = n-1;
            int sum = 0;
            while(start<end){
                sum = nums[i]+nums[start]+nums[end];
                if(sum == 0){
                    List<Integer> triplet = new ArrayList<>();
                    triplet.add(nums[i]);
                    triplet.add(nums[start]);
                    triplet.add(nums[end]);
                    ans.add(triplet);
                    start++;
                    end--;

                    while(start<n && nums[start]==nums[start-1]) start++;
                    while(end>0 && nums[end]==nums[end+1]) end--;
                }
                else if(sum>0){
                    end--;
                }
                else{
                    start++;
                }
            }
        }

        return ans;
    }
}
