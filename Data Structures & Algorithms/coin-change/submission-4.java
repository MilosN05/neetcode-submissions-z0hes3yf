class Solution {
    public int coinChange(int[] coins, int amount) {


        if (amount ==0)
            return 0;


        Arrays.sort(coins);

        int i=0;
        for (int k=1;k<coins.length;k++) {
            if (coins[i]<=coins[k] && coins[k]<=amount)
                i=k;
        }


        

        
        
        return dfs(i,coins,amount, 0,0, -1);
    }

    public int dfs(int i, int[] coins, int amount, int curAmount, int steps,int minSteps) {
        if (curAmount>amount || (steps>=minSteps && minSteps!=-1))
            return -1;

        if (curAmount==amount)
            return steps;

        
        
        for (int k=i;k>=0;k--) {

            int curSteps = dfs(k,coins,amount,curAmount+coins[k],steps+1, minSteps);
            if (curSteps!=-1) 
                minSteps=curSteps;
       
        }
        return minSteps;
    }
}
