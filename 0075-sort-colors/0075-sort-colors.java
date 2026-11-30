class Solution {
    
    public void sortColors(int[] nums) {

        for(int i = 0; i <= nums.length; i++){

            int temp = 0;

            for(int j = i + 1; j <= nums.length - 1; j++){

                if(nums[i] > nums[j]){

                    temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                }
            }
        }    
    }
}