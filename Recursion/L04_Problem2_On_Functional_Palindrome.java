public class L04_Problem2_On_Functional_Palindrome {

    public static boolean isPalindrome(String s, int i) {

        if (i >= s.length()/2) return true;

        if (s.charAt(i) != s.charAt(s.length() - 1 -i)) return false;
        else return isPalindrome(s, i+1);
    }
    public static void main(String[] args) {
        
        String s = "MADaM";
        System.out.println("check is Palindrome: " + isPalindrome(s, 0));
        System.out.println("check is Palindrome: " + isPalindrome("caac", 0));
        System.out.println("check is Palindrome: " + isPalindrome("civic", 0));
        System.out.println("check is Palindrome: " + isPalindrome("civice", 0));
        System.out.println("check is Palindrome: " + isPalindrome("rbrbbrbr", 0));
    }
}
