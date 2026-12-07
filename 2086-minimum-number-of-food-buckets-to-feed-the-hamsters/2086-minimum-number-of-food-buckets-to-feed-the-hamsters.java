class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int count = 0, last = -2;               // last = index of the most recent bucket
        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) != 'H' || last == i - 1) continue;
            if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                count++;
                last = i + 1;                   // right side also feeds the next hamster
            } else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                count++;
                last = i - 1;
            } else {
                return -1;
            }
        }
        return count;
    }
}