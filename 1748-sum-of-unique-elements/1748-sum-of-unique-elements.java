class Solution {
    public int sumOfUnique(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
         HashSet<Integer> set1 = new HashSet<>();
        for(int a : nums){
            if(set.contains(a)){ set.remove(a);
            set1.add(a);}
            else if(!set1.contains(a)){
            set.add(a);
            }
        }
        int sum =0;

       for(int a : set){

        sum += a;
       }
        return sum;
      
        
    }
}