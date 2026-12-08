class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[]pref=new long[n];
        pref[0]=nums[0];
        for(int i=1;i<n;i++){
            pref[i]=nums[i]+pref[i-1];
        }
        int idx=0;
        long min=Long.MAX_VALUE;
        for(int i=0;i<n;i++){
            long a=pref[i]/(i+1);
        long b=pref[n-1]-pref[i];
    
        long c=b;
            if((n-i-1)!=0)
             c=b/(n-i-1);

            long r=Math.abs(a-c);
             if(min>r){
                min=r;
                idx=i;
             }
        }
        return idx;
    }
}