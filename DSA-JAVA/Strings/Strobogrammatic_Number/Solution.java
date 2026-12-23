public class Solution {

    public static boolean isStrobogrammatic(String s) {
        int i = 0;
        int j = s.length() - 1;

        while (i <= j) {
            char left = s.charAt(i);
            char right = s.charAt(j);

            if ((left == '0' && right == '0') ||
                (left == '1' && right == '1') ||
                (left == '8' && right == '8') ||
                (left == '6' && right == '9') ||
                (left == '9' && right == '6')) {

                i++;
                j--;
            }
            else {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        String s = "69";

        System.out.println("Input: " + s);
        System.out.println("Is Strobogrammatic: " + isStrobogrammatic(s));
    }
}
