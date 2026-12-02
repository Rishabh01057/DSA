class Solution {
    public int findNumbers(int[] nums) {
        return findEven(nums,0,0);
    }
    static int countNumber(int n){
        if(n==0){
            return 0;
        }
        return 1+countNumber(n/10);
    }
    static int findEven(int[] nums,int index,int count){
        if(index==nums.length){
            return count;
        }
        int digits=countNumber(nums[index]);
        if(digits%2==0){
            count=count+1;
        }
        return findEven(nums,index+1,count);
    }
}