class Solution {
    public int[] numberGame(int[] nums) {
        int n=nums.length;
        int arr[]=new int[n];
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                if(nums[j]>nums[j+1]){
                    int temp=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;
                }
            }
        }
        for(int i=0;i<nums.length;i=i+2){
            arr[i]=nums[i+1];
            arr[i+1]=nums[i];
        }
        return arr;
        
    }
}