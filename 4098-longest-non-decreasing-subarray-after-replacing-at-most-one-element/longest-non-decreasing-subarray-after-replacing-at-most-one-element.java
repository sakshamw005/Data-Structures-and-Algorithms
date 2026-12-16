class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] la = new int[n];
        int[] ra = new int[n];

        Arrays.fill(la, 1);
        Arrays.fill(ra, 1);

        int ans = 1;

        for(int i = 1 ; i<n ; i++){
            if(nums[i-1] <= nums[i]){
                la[i] = la[i-1] + 1;
            }
            ans = Math.max(ans,la[i]);
        }

        for(int i = n-2 ; i>=0 ; i--){
            if(nums[i] <= nums[i+1]){
                ra[i] = ra[i+1] + 1;
            }
        }

        for(int i = 0 ; i<n ; i++){
            int a = (i == 0) ? 0 : la[i-1];
            int b = (i == n-1) ? 0 : ra[i+1];

            if(i > 0 && i < n-1 && nums[i-1] > nums[i+1]){
                ans = Math.max(ans,Math.max(a+1,b+1));
            }
            else{
                ans = Math.max(ans,a+b+1);
            }
        }
        return ans;
    }
}