class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> s1 = new HashSet<>();
        Set<Integer> s2 = new HashSet<>();
        for( int a : nums1){

            s1.add(a);
        }
        for(int i=0 ; i< nums2.length ; i++){
            int b = nums2[i];
            if(s1.contains(b)){
                s2.add(b);
            }
        }
        int size = s2.size();
        int arr[] = new int [size];
  int i =0; 
  for(int s : s2){
    arr[i++] = s;
  }
  return arr;
    }
}