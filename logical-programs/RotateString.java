class RotateString {
    public static void main(String args[]) {
        String s = "abcde";
        String goal = "cdeab";
        boolean response = rotate(s, goal);
        System.out.println("output: " + response); 
    }

    public static boolean rotate(String s, String goal){
        if(s.length() != goal.length())
            return false;

        String check = s + s;

        return check.contains(goal);
    }
}