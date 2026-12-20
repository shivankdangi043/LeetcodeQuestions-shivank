class Solution {
    public int numIdenticalPairs(int[] nums) {
        int total =0;

      //  HashMap<Integer,Integer> map = new HashMap<>();
        for(int i =0; i<nums.length-1; i++){

            int count =0;
            for(int j = i+1; j< nums.length; j++){
                  if(nums[i] == nums[j])
                    count++;
            }
                  
         total+= count;

        
        }
        return total;

        

    }
    }
