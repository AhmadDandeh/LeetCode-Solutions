class Solution {
    public int alternateDigitSum(int n) {
        int i =0, sum =0;
        boolean status = true;
        while(n>0){
            if(status){
                sum += n%10;
                status = false;
            }
            else{
                sum -= n%10;
                status = true;
            }
            n /= 10;
        }
        return status? -1*sum:sum;
    }
}