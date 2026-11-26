class Solution {
    public int missingNumber(int[] nums) {

        int small = 0;
        int g = 0;
        int n = nums.length;
        int k = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] > g) {
                g = nums[i];
            }
        }
        int l=nums[0];

                for (int i = 0; i < n; i++) {
            if (nums[i] < l) {
                l= nums[i];
            }
        }
        if(small!=l && small<l){
            return small;
        }

        int[] num2 = new int[n+1];

        for (int i = 0; i <= g; i++) {
            num2[i] = i;
        }

        for (int i = 0; i <= g; i++) {
            k = num2[i];

            for (int j = 0; j < n; j++) {
                if (k == nums[j]) {
                    break;
                }
                if (j == n - 1 && k != nums[j]) {
                    return k;
                }
            }
        }
        return g+1;
    }

}

