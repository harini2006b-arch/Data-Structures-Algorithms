class Solution {
    public boolean isPalindrome(int x) {
        if(x < 0) {
            return false;
        }
        if(x!=0 && x%10 == 0){
            return false;
        }
        int original = x;
        int n=x;
        int rev = 0;
        while(n > 0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n = n / 10;
        }
        if(rev == original) {
            return true;
        }
        else {
            return false;
        }
    }
}
