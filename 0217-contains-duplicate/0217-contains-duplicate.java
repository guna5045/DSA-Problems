class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int x :nums){
            if(set.add(x)==false){
                return true;
            }
        }
        return false;
    }
}