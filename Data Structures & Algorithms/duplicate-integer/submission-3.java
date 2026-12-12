class Solution {
    public boolean hasDuplicate(int[] nums){
        int count = 0;
        

        for(int i = 0; i<nums.length-1;i++){
             for(int j = 0; j<nums.length;j++){
                if(nums[i] == nums[j] && j != i)
                count++;
             }
             if (count>0)
             return true;
        }
        return false;
    }
 
    }

