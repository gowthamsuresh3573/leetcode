class Solution {
    public int subtractProductAndSum(int n) {
        int temp=n;
        int c=0;
        while(n!=0){
n=n/10;
c++;
        }
        n=temp;
        int product=1,sum=0;
        while(n!=0){
            int last=n%10;
            product*=last;
            sum+=last;
            n=n/10;
        }
        return product-sum;
    }
}
