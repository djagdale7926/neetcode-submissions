class Solution {
    public int[] applyOperations(int[] nums) {
        int len=nums.length;
        for(int i=0;i<len-1;i++){
            if(nums[i]==nums[i+1]){
                nums[i]=nums[i]*2;
                nums[i+1]=0;
            }
        }
        List<Integer> arr= new ArrayList<>();
        for(int num:nums){
            if(num!=0){
                arr.add(num);
            }
        }
        for(int i=0;i<len;i++){
            nums[i]= i<arr.size()? arr.get(i):0;
        }
        return nums;
    }
}
