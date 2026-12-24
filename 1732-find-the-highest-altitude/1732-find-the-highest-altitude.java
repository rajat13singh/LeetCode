class Solution {
    public int largestAltitude(int[] gain) {
        int[] altitude=new int[gain.length+1];
        altitude[0]=0;
        for(int i=0;i<gain.length;i++){
            altitude[i+1]=gain[i]+altitude[i];
        }
        int l=altitude[0];
        for (int i:altitude){
            if(i>l){
                l=i;
            }
        }
        return l;      
    }
}