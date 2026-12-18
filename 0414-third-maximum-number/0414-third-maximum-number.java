class Solution {
    public int thirdMax(int[] nums) {
        long l = Long.MIN_VALUE;
        long sl = Long.MIN_VALUE;
        long tl = Long.MIN_VALUE;

        for (int i : nums) {
            if (i > l) {
                tl = sl;
                sl = l;
                l = i;
            } else if (i > sl && i < l) {
                tl = sl;
                sl = i;
            } else if (i > tl && i < sl) {
                tl = i;
            }
        }
        return (int) (tl == Long.MIN_VALUE ? l : tl);
    }
}