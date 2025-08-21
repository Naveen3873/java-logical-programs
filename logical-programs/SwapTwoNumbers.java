class Swap {
    public static void main(String args[]) {
        int a = 10;
        int b = 20;

        // a = a + b; // 10 + 20 = 30 a
        // b = a - b; // 30 - 20 = 10 b
        // a = a - b; // 30 - 10 = 20 a
        // System.out.println("a: "+a);
        // System.out.println("b: "+b);

        // 3. Swapping a and b using XOR 
        a = a ^ b;
        System.out.println("After swapping, a = " + a); 
        b = a ^ b; 
        a = a ^ b; 
        System.out.println("After swapping, a = " + a + " and b = " + b); 
    }
}