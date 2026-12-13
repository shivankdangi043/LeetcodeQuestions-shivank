class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> st = new HashSet<>();

        for( int i = 0 ; i < nums.length; i++){
            int el = nums[i];
            if(st.contains(el) == true ) return true; 
            
            st.add(el);
        }

        return false;
    }
}