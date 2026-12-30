class Solution {
    int maxVal(int[] piles){
        int max = 0;
        for(int p:piles){
            max = Math.max(max,p);
        }
        return max;
    }

    long totalHours(int[] piles,int hour){
        long totalHours = 0;
        for(int p:piles){
            totalHours += (long)Math.ceil((double)p/hour);
        }
        return totalHours;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = maxVal(piles);

        while(low<=high){
            int mid = low+(high-low)/2;

            long time = totalHours(piles,mid);

            if(time<=h){
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }

        return low;
    }
}
