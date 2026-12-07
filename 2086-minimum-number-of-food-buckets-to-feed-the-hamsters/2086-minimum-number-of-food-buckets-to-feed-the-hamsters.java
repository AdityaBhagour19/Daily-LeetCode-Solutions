class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        int b=0;//for buckets
        for(int i=0;i<n;i++){
            if(hamsters.charAt(i)=='H'){
                if(i+1<n && hamsters.charAt(i+1)=='.'){
                    b++;//we put a food bucket at i+1 
                    i+=2;//we skip i+1 (the bucket) and i+2(already fed by the bucket) 
                }
                else if(i>0 && hamsters.charAt(i-1)=='.')b++;
                else return -1;
            }
        }
        return b;
    }
}