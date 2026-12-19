class Solution {
    public int removeElement(int[] nums, int val) {
        int k = 0; // # of non-val elements

        for (int i = nums.length - 1; i >= 0; i--) {
            if (k > 0 && nums[i] == val) {
                for (int j = 0; j < k; j++) {
                    nums[i + j] = nums[i + j + 1];
                }
            } else if (nums[i] != val) {
                k++;
            }
        }
        return k;
    }
}