class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        
        
        Set<Integer> s1 = new HashSet<>();
        Set<Integer> s2 = new HashSet<>();

      for(int a : nums1){
        s1.add(a);
      }
      for(int b : nums2){
        s2.add(b);
      }

       List<Integer> l1 = new ArrayList<>();
        List<Integer> l2 = new ArrayList<>();

        for(int c : s1){
            if(!s2.contains(c)){
                l1.add(c);
            }
        }
        
        for(int d : s2){
            if(!s1.contains(d)){
                l2.add(d);
            }
        }
        List<List<Integer>> ans = new ArrayList<>();
        ans.add(l1);
        ans.add(l2);



return ans;
        
    }
}