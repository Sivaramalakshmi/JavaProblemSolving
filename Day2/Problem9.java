package JavaProblemSolving.Day2;

class Solution {
    public int reverse(int x) {
        int reverse = 0;
        int digit;
        while(x!=0){
            digit = x%10;
            reverse=reverse*10+digit;
            x=x/10;
        }
        return reverse;
    }
}