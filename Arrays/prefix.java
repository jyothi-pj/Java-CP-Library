public class PrefixSum {

    static long[] prefixSum(int[] a) {

        long[] pre = new long[a.length + 1];

        for (int i = 0; i < a.length; i++)
            pre[i + 1] = pre[i] + a[i];

        return pre;
    }
   static long[] suffixSum(int[] a) {

    long[] suf = new long[a.length + 1];

    for (int i = a.length - 1; i >= 0; i--)
        suf[i] = suf[i + 1] + a[i];

    return suf;
}
}
