public class StringReversal {
    public static String stringReverseInBuilt(String s){
        StringBuilder sb = new StringBuilder(s);
        return sb.reverse().toString();
    }

    public static String stringReverseImpl(String s){
        int length = s.length();
        String result= "";
        for(int i=length-1; i>=0; i--){
            result += s.charAt(i);
        }
        return result;
    }

}
