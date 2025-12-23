//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.print("Basic Program");
        System.out.println("String Reversal");
        String s1 = "automation";
        System.out.println("Using inBuilt: "+ StringReversal.stringReverseInBuilt(s1));
        System.out.println("Without Using inBuilt: "+ StringReversal.stringReverseImpl(s1));

        String s2 = "madhjdam";
        System.out.println("Palindrome check");
        System.out.println("Using inBuilt: "+ PalindromeCheck.isPalindromeInBuilt(s2));
        System.out.println("Without using inBuilt: "+ PalindromeCheck.isPalindromeImpl(s2));

    }
}