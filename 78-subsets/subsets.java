import java.util.*;
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
       return helper(nums,nums.length-1);
    }
    static List<List<Integer>> helper(int[] nums,int index){
        if(index<0){
          List<List<Integer>> list=new ArrayList<>();
          list.add(new ArrayList<>());
          return list;
        }
          List<List<Integer>> list=helper(nums,index-1);
        int size=list.size();
        for(int i=0;i<size;i++){
            List<Integer> inner=new ArrayList<>(list.get(i));
            inner.add(nums[index]);
            list.add(inner);
        }
        return list;
    }
}