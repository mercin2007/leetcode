class Solution {
    public boolean canPartition(int[] nums) {
        int sm = 0, n = nums.length;
        for (int i = 0; i < n; i++) sm += nums[i];
        if (sm % 2 == 1) return false;
        long[] bit = new long[157];
        bit[0] = 1L;
        int h = sm / 2;
        for (int i : nums) {
            int ws = i >> 6, bs = i & 63;
            for (int w = 156; w >= ws; w--) {
                long v = bit[w - ws] << bs;
                if (bs != 0 && w - ws - 1 >= 0) v |= bit[w - ws - 1] >>> (64 - bs);
                bit[w] |= v;
            }
            bit[156] &= (1L << 17) - 1;
            if (((bit[h >> 6] >>> (h & 63)) & 1L) == 1L) return true;
        }
        return ((bit[h >> 6] >>> (h & 63)) & 1L) == 1L;
    }
}