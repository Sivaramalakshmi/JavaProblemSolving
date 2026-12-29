package JavaProblemSolving.Day2;

class Problem8 {
    public boolean isPalindrome(int x) {
        int reverse = 0;
        int digit;
        int original = x;

        while(x>0){
            digit = x%10;
            reverse = reverse*10+digit;
            x=x/10;
        }

        if(original==reverse){
            return true;
        }

        else{
            return false;
        }
    }
}