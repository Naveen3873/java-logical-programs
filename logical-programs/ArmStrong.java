class ArmStrong {
    public static void main(String args[]) {
        int num = 153;
        int sum = 0, res, temp;
        temp = num;
        while(num > 0) {
            res = num % 10; //3
            num = num / 10; //15
            sum += res * res * res; 
        }
        if(temp == sum)
            System.out.println(temp + " is armstrong");
        else
            System.out.println(temp + " not an armstrong");

    }
}