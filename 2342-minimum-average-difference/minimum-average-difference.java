class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] l = new long[nums.length] ;
        long[] r = new long[nums.length] ;
        long sum = 0 ;
        for(int i = 0 ; i < nums.length ; i++){
            sum += nums[i] ;
            l[i] = sum / (i+1) ;
        }
        sum = 0 ;
        for(int i = nums.length - 1 ; i>=0 ; i--){
            sum += nums[i] ;
            r[i] = sum / (nums.length - i) ;
        }
        // for(int i : l)System.out.print(i+" ") ;
        // System.out.println("**");
        // for(int i : r)System.out.print(i+" ") ;
        // return 0;
        int ans = -1 ;
        long curmin = Long.MAX_VALUE ;
        for(int i = 0 ; i<nums.length ; i++){
            long right = (i == nums.length-1) ? 0 : r[i+1];
            long val = Math.abs(l[i] - right);
            if(val < curmin){
                curmin = val ;
                ans = i ;
            }
        }
        return ans;
    }
}