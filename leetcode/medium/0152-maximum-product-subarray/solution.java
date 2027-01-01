class Solution {
    public int maxProduct(int[] nums) {

        int currentMax = nums[0];
        int currentMin = nums[0];
        int maxProduct = nums[0];

        for (int i = 1; i < nums.length; i++) {

            int num = nums[i];

            int prevMax = currentMax;
            int prevMin = currentMin;

            currentMax = Math.max(num,
                    Math.max(prevMax * num, prevMin * num));

            currentMin = Math.min(num,
                    Math.min(prevMax * num, prevMin * num));

            maxProduct = Math.max(maxProduct, currentMax);
        }

        return maxProduct;

    }
}