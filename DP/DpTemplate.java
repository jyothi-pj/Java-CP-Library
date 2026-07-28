import java.util.*;

public class DPTemplate {


    // Fibonacci using Memoization

    static int fibMemo(int n, int[] dp) {


        if(n <= 1)
            return n;


        if(dp[n] != -1)
            return dp[n];


        return dp[n] =
                fibMemo(n-1,dp)
                +
                fibMemo(n-2,dp);
    }




    // Fibonacci using Tabulation

    static int fibTab(int n) {


        if(n <= 1)
            return n;


        int[] dp = new int[n+1];


        dp[0] = 0;
        dp[1] = 1;


        for(int i=2;i<=n;i++) {

            dp[i] = dp[i-1] + dp[i-2];
        }


        return dp[n];
    }




    // 0/1 Knapsack

    static int knapsack(int[] wt,
                        int[] val,
                        int capacity) {


        int n = wt.length;


        int[][] dp = new int[n+1][capacity+1];


        for(int i=1;i<=n;i++) {

            for(int w=1;w<=capacity;w++) {


                if(wt[i-1] <= w) {

                    dp[i][w] =
                            Math.max(
                            val[i-1] + dp[i-1][w-wt[i-1]],
                            dp[i-1][w]);
                }

                else {

                    dp[i][w] = dp[i-1][w];
                }
            }
        }


        return dp[n][capacity];
    }





    // Coin Change Number of Ways

    static int coinChange(int[] coins,int amount) {


        int[] dp = new int[amount+1];


        dp[0] = 1;


        for(int coin: coins) {

            for(int i=coin;i<=amount;i++) {

                dp[i] += dp[i-coin];
            }
        }


        return dp[amount];
    }





    // Longest Common Subsequence

    static int lcs(String a,String b) {


        int n=a.length();

        int m=b.length();


        int[][] dp=new int[n+1][m+1];


        for(int i=1;i<=n;i++) {

            for(int j=1;j<=m;j++) {


                if(a.charAt(i-1)==b.charAt(j-1))

                    dp[i][j]=1+dp[i-1][j-1];


                else

                    dp[i][j]=Math.max(
                            dp[i-1][j],
                            dp[i][j-1]);
            }
        }


        return dp[n][m];
    }
