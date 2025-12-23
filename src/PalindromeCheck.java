public class PalindromeCheck {
    public static boolean isPalindromeInBuilt(String s){
        StringBuilder sb = new StringBuilder(s);
        return s.contentEquals(sb.reverse());
    }

    public static boolean isPalindromeImpl(String s){
        int length = s.length();
        boolean result = false;
        for(int i=0; i<length; i++){
            if(s.charAt(i) != s.charAt(length-1-i)){
                return false;
            }
        }
        return true;
    }
}
