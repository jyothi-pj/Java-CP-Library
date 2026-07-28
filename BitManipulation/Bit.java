import java.util.*;

public class BitTemplate {


    // Check ith bit is set or not
    static boolean checkBit(int n, int i) {

        return ((n >> i) & 1) == 1;
    }



    // Set ith bit
    static int setBit(int n, int i) {

        return n | (1 << i);
    }



    // Clear ith bit
    static int clearBit(int n, int i) {

        return n & ~(1 << i);
    }



    // Toggle ith bit
    static int toggleBit(int n, int i) {

        return n ^ (1 << i);
    }



    // Count number of set bits
    static int countSetBits(int n) {

        int count = 0;


        while(n > 0) {

            count += (n & 1);

            n >>= 1;
        }


        return count;
    }



    // Count set bits using Brian Kernighan Algorithm

    static int countBitsFast(int n) {

        int count = 0;


        while(n > 0) {

            n = n & (n - 1);

            count++;
        }


        return count;
    }



    // Check power of two

    static boolean isPowerOfTwo(int n) {

        return n > 0 && (n & (n - 1)) == 0;
    }



    // Remove lowest set bit

    static int removeLowestSetBit(int n) {

        return n & (n - 1);
    }



    // Get lowest set bit value

    static int lowestSetBit(int n) {

        return n & (-n);
    }



    // XOR of numbers from 1 to n

    static int xorTillN(int n) {

        if(n % 4 == 0)
            return n;

        if(n % 4 == 1)
            return 1;

        if(n % 4 == 2)
            return n + 1;


        return 0;
    }



    // Swap two numbers using XOR

    static void xorSwap(int[] a) {

        a[0] = a[0] ^ a[1];

        a[1] = a[0] ^ a[1];

        a[0] = a[0] ^ a[1];
    }



  

}
