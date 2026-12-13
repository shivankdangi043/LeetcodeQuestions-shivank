class Solution {
    public boolean containsDuplicate(int[] nums) {

        Set<Integer> set = new HashSet<>();
        int n = nums.length;
        for(int i=0; i<n ; i++){
            int a = nums[i];
            if(set.contains(a)==true) return true;
         set.add(a);


        }
        return false;
        
    }
}