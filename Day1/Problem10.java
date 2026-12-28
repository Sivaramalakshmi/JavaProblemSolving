package JavaProblemSolving.Day1;

class Problem10 {
    public int xorOperation(int n, int start) {
        int nums[] = new int[n];
        int sum=0;

        for(int i=0;i<nums.length;i++){
            nums[i] = start+2*i;
            sum = sum^nums[i];
        }
        return sum;
    }
}
