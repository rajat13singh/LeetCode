class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int e=0;
        int o=0;
        while(o<nums.length){
            if(nums[o]%2==0){
                swap(e,o,nums);
                e++;
            }
            o++;
        }
        return nums;
        }
        public static void swap(int e,int o,int[] nums){
            int temp=nums[e];
            nums[e]=nums[o];
            nums[o]=temp;
        }
        
    }
