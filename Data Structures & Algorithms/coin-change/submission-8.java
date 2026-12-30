class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] arrayOfAmounts = new int[amount+1];

        for (int i=0;i<arrayOfAmounts.length;i++) {
            arrayOfAmounts[i]=amount+1;
        }
        
        arrayOfAmounts[0]=0;

        for (int currentAmount=1;currentAmount<=amount;currentAmount++)
            for (int coin: coins) {
                if (currentAmount - coin >=0)
                    arrayOfAmounts[currentAmount]=Math.min(arrayOfAmounts[currentAmount],1+arrayOfAmounts[currentAmount-coin]);
            }
        


        return arrayOfAmounts[amount] !=amount+1 ? arrayOfAmounts[amount]:-1;


    }
}
