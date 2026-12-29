class Solution {
    public int maxIceCream(int[] costs, int coins) {
        int icecreams = 0;
        Arrays.sort(costs);
        for (int i : costs)
        {
            if(i <= coins)
            {
                icecreams++;
                coins = coins-i;
            
            }
        }
        return icecreams;
    }
}