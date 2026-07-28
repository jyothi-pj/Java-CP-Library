public class PrefixSum {

    static long[] prefixSum(int[] a) {

        long[] pre = new long[a.length + 1];

        for (int i = 0; i < a.length; i++)
            pre[i + 1] = pre[i] + a[i];

        return pre;
    }

}
