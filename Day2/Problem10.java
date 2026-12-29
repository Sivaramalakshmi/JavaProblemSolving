package JavaProblemSolving.Day2;

class Problem10 {
    public int subtractProductAndSum(int n) {
        int digit;
        int sum=0,product =1;
        int result;

        while(n>0){
            digit=n%10;
            sum+=digit;
            product*=digit;
            n=n/10;
        }
        result=product-sum;

        return result;
    }
}
