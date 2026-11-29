class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> ans = new HashSet<>();
        int n = nums.length;
        for(int i = 0 ; i < n ; i++){
            Set<Integer> temp = new HashSet<>();
            for(int j = i+1 ; j < n ; j++){
                
                int currSum = nums[i]+nums[j];
                int rem = -1*currSum;

                if(temp.contains(rem)){
                     ArrayList<Integer> t = new ArrayList<>(Arrays.asList(nums[i] , nums[j] , rem));
                     Collections.sort(t);
                     ans.add(t);     
                }

                temp.add(nums[j]);

              
            }
        }

        return new ArrayList<>(ans);
    }
}