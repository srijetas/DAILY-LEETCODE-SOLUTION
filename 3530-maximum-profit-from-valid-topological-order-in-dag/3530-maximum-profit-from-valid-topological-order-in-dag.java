class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] need=new int[n];

        for(int[] edge:edges){
            int u=edge[0];
            int v=edge[1];
            need[v] |=(1<<u);
        }

        int size=1<<n;
        int[] dp=new int[size];

        java.util.Arrays.fill(dp,-1);
        dp[0]=0;

        for(int mask=0;mask<size;mask++){
            if (dp[mask]==-1) continue;

            int pos=Integer.bitCount(mask)+1;

            for(int node=0;node<n;node++){
                if ((mask & (1<<node) )!=0) continue;

                if ((mask & need[node])==need[node]){
                    int newMask=mask | (1<<node);

                    dp[newMask] = Math.max(
                        dp[newMask],
                        dp[mask]+score[node]*pos
                    );
                }
            }
        }

        return dp[size-1];
    }
}