class Palindrome {
    public static void main(String args[]) {
        int num = 12321;
        int rev = 0, rem = 0;;
        int temp = num;
        while(num > 0) {
            rem = num % 10;
            rev = (rev * 10) + rem;
            num = num / 10;
        }
        if(temp == rev) 
            System.out.println(temp + " is palindrome");
        else
            System.out.println(temp + " is not palindrome");
    }
}