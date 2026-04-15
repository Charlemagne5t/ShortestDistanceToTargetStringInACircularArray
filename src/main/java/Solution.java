class Solution {
    public int closestTarget(String[] words, String target, int startIndex) {
        int n = words.length;
        int res = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            if (words[i].equals(target)) {
                res = Math.min(res, Math.min(
                                Math.abs(i - startIndex),
                                Math.min(n - i + startIndex, i + n - startIndex)
                        )
                );
            }
        }

        return res == Integer.MAX_VALUE ? -1 : res;
    }
}