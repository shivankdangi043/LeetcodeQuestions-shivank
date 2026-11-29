class Solution {
    public void sortColors(int[] nums) {
        int redcount = 0;
        int whitecount =0;
        int bluecount = 0;
        for(int i=0 ; i< nums.length; i++){
            if(nums[i] == 0) {
                redcount++;
            }
            else if(nums[i]==1){

             whitecount++;
            }
           else if(nums[i] == 2) {
    bluecount++;
}
        }
         int index = 0;

        while (redcount > 0) {
            nums[index++] = 0;
            redcount--;
        }
         while (whitecount > 0) {
            nums[index++] = 1;
            whitecount--;
        }
         while (bluecount > 0) {
            nums[index++] = 2;
            bluecount--;
        }

    }
}