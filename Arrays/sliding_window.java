// Sliding Window Utilities (Class: SW)
static class SW {

    // Purpose: Maximum Sum of Fixed Size Window
    // Input: int[] array, int windowSize
    // Output: int
    public static int maxSum(int[] a, int k) {

        int n = a.length;
        int sum = 0;
        int ans = Integer.MIN_VALUE;

        for (int r = 0, l = 0; r < n; r++) {

            sum += a[r];

            if (r - l + 1 > k)
                sum -= a[l++];

            if (r - l + 1 == k)
                ans = Math.max(ans, sum);
        }

        DBG.log("SW.maxSum", ans);
        return ans;
    }

    // Purpose: Minimum Sum of Fixed Size Window
    // Input: int[] array, int windowSize
    // Output: int
    public static int minSum(int[] a, int k) {

        int n = a.length;
        int sum = 0;
        int ans = Integer.MAX_VALUE;

        for (int r = 0, l = 0; r < n; r++) {

            sum += a[r];

            if (r - l + 1 > k)
                sum -= a[l++];

            if (r - l + 1 == k)
                ans = Math.min(ans, sum);
        }

        DBG.log("SW.minSum", ans);
        return ans;
    }

    // Purpose: Longest Subarray with Sum <= K (Positive Numbers)
    // Input: int[] array, int limit
    // Output: int
    public static int longestSumLEK(int[] a, int k) {

        int sum = 0;
        int ans = 0;

        for (int r = 0, l = 0; r < a.length; r++) {

            sum += a[r];

            while (sum > k)
                sum -= a[l++];

            ans = Math.max(ans, r - l + 1);
        }

        DBG.log("SW.longestSumLEK", ans);
        return ans;
    }

    // Purpose: Longest Substring Without Repeating Characters
    // Input: String
    // Output: int
    public static int unique(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        int ans = 0;

        for (int r = 0, l = 0; r < s.length(); r++) {

            char ch = s.charAt(r);

            map.put(ch, map.getOrDefault(ch, 0) + 1);

            while (map.get(ch) > 1) {

                char c = s.charAt(l++);

                map.put(c, map.get(c) - 1);

                if (map.get(c) == 0)
                    map.remove(c);
            }

            ans = Math.max(ans, r - l + 1);
        }

        DBG.log("SW.unique", ans);
        return ans;
    }

    // Purpose: Longest Substring with At Most K Distinct Characters
    // Input: String, int K
    // Output: int
    public static int atMostK(String s, int k) {

        HashMap<Character, Integer> map = new HashMap<>();

        int ans = 0;

        for (int r = 0, l = 0; r < s.length(); r++) {

            char ch = s.charAt(r);

            map.put(ch, map.getOrDefault(ch, 0) + 1);

            while (map.size() > k) {

                char c = s.charAt(l++);

                map.put(c, map.get(c) - 1);

                if (map.get(c) == 0)
                    map.remove(c);
            }

            ans = Math.max(ans, r - l + 1);
        }

        DBG.log("SW.atMostK", ans);
        return ans;
    }
}
// CALL SYNTAX: Sliding Window (Class: SW)

// int ans = SW.maxSum(arr, k);

// int ans = SW.minSum(arr, k);

// int ans = SW.longestSumLEK(arr, k);

// int ans = SW.unique(str);

// int ans = SW.atMostK(str, k);
