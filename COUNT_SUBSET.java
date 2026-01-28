import java.util.*;

class Solution {
    public int countSubset(int[] arr, int k) {   // <-- method name fixed
        int n = arr.length;
        int mid = n / 2;

        // Left half
        int[] left = Arrays.copyOfRange(arr, 0, mid);
        // Right half
        int[] right = Arrays.copyOfRange(arr, mid, n);

        List<Long> leftSums = getSubsetSums(left);
        List<Long> rightSums = getSubsetSums(right);

        Collections.sort(rightSums);

        int count = 0;
        for (long sumLeft : leftSums) {
            long target = k - sumLeft;
            count += upperBound(rightSums, target) - lowerBound(rightSums, target);
        }
        return count;
    }

    private List<Long> getSubsetSums(int[] nums) {
        List<Long> sums = new ArrayList<>();
        int n = nums.length;
        int total = 1 << n;
        for (int mask = 0; mask < total; mask++) {
            long sum = 0;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) sum += nums[i];
            }
            sums.add(sum);
        }
        return sums;
    }

    private int lowerBound(List<Long> list, long target) {
        int lo = 0, hi = list.size();
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (list.get(mid) < target) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }

    private int upperBound(List<Long> list, long target) {
        int lo = 0, hi = list.size();
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (list.get(mid) <= target) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }
}