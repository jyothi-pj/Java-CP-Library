public class BinarySearch {

    static int lowerBound(int[] a, int x) {

        int l = 0;
        int r = a.length;

        while (l < r) {

            int mid = (l + r) / 2;

            if (a[mid] < x)
                l = mid + 1;
            else
                r = mid;
        }

        return l;
    }

    static int upperBound(int[] a, int x) {

        int l = 0;
        int r = a.length;

        while (l < r) {

            int mid = (l + r) / 2;

            if (a[mid] <= x)
                l = mid + 1;
            else
                r = mid;
        }

        return l;
    }
}
