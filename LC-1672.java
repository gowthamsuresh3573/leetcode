class Solution {
    public int maximumWealth(int[][] accounts) {
        int customer=0;
        int richest=0;
        for(int i=0;i<accounts.length;i++){
for(int j=0;j<accounts[i].length;j++){
    customer+=accounts[i][j];
    if(richest<customer)
    richest=customer;
}
customer=0;
        }
        return richest;
    }
}
