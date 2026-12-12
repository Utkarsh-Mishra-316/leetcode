class Solution {
    public long maxProduct(int[] nums) {
        int cnt = 0;
        long min = Long.MAX_VALUE;
        long min2 = Long.MAX_VALUE;
        long max1 = Long.MIN_VALUE;
        long max2 = Long.MIN_VALUE;
        long max3 = Long.MIN_VALUE;

        for (int num : nums) {
            long val = num;

            if (val < 0) {
                cnt++;
            }

            if (val < min) {
                min2 = min;
                min = val;
            } else if (val < min2) {
                min2 = val;
            }

            if (val > max1) {
                max3 = max2;
                max2 = max1;
                max1 = val;
            } else if (val > max2) {
                max3 = max2;
                max2 = val;
            } else if (val > max3) {
                max3 = val;
            }
        }

        long mul = max1 * max2 * max3; // Without replacement value in the chosen 3
        long maxPair = Math.max(max1 * max2, min * min2);
        long minPair = Math.min(Math.min(min * max1, min2 * max1), max1 * max2);

        mul = Math.max(mul, 100000L * maxPair);
        mul = Math.max(mul, -100000L * minPair);

        return mul;
    }
}