class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        int[] solution=new int[2];
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                if(i!=j){
                    if(nums[i]+nums[j]==target){
                        solution[0]=i;
                        solution[1]=j;
                        return solution;
                    }

                }
            }
        }
        return solution;
    }
}