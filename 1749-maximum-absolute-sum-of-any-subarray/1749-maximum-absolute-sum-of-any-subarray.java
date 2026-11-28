class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int BestEnding= nums[0];
        int res=nums[0];
        int BestStart=nums[0];
        int Res=nums[0];
        for(int i=1;i<nums.length; i++){
            int v1=BestEnding+nums[i];
            int v2=nums[i];
            BestEnding=Math.max(v1,v2);
            res=Math.max(res,BestEnding);

            int v3=BestStart+nums[i];
            int v4=nums[i];
            BestStart=Math.min(v3,v4);
            Res=Math.min(Res,BestStart);
           
        } return Math.max(res,Math.abs(Res));
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna