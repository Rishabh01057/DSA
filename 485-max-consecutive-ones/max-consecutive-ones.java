class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
       return max(nums,0,0,0); 
    }
    static int max(int[] nums,int index,int count,int maxCount){
        
        if(index==nums.length){
            return maxCount;
        }
        int digits=nums[index];
     
      
      if(digits==1){
        count=count+1;
if(count>maxCount){
        maxCount=count;
       
      }
      }
      
      
      else{
        count=0;
      }
      
      return max(nums,index+1,count,maxCount);
    }
}