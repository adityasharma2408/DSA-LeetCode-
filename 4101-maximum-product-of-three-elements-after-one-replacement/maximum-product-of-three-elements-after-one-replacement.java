class Solution {
    public long maxProduct(int[] nums) {

        long a = 0;
        long b = 0;

        for (int i = 0; i < nums.length; i++) {

            long c = Math.abs((long) nums[i]);

            if (c > a) {
                b = a;
                a = c;
            }
            else if (c > b) {
                b = c;
            }
        }

        return a * b * 100000L;
    }
}