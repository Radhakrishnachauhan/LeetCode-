class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int totalsum=nums[0];
        int maxbestEnd=nums[0];
        int maxres=nums[0];
        int minBest=nums[0];
        int minres=nums[0];

        for(int i=1; i<nums.length; i++){
            totalsum+=nums[i];
            int v1=maxbestEnd+nums[i];
            int v2=nums[i];
            maxbestEnd=Math.max(v1,v2);
            maxres=Math.max(maxres,maxbestEnd);

            int v3=minBest+nums[i];
            int v4=nums[i];
            minBest=Math.min(v3,v4);
            minres=Math.min(minres,minBest);
        }
        if(maxres<0){
          return maxres;  
        }
        
        return Math.max(maxres,totalsum-minres);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna