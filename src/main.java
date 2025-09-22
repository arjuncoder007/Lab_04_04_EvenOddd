public class main
{
    public static void main(String[] args) {
        int numToExamine = 13; // Hard-coded value [cite: 154]
        int remainder;

        // Use the modulo operator to get the remainder when divided by 2
        remainder = numToExamine % 2;

        // A remainder of 0 means the number is even.
        // A remainder of 1 means the number is odd.
        System.out.println("The number to examine is: " + numToExamine);
        System.out.println(numToExamine + " % 2 = " + remainder);
        System.out.println("A result of 0 indicates EVEN, a result of 1 indicates ODD.");
        System.out.println("Therefore, the number " + numToExamine + " is ODD.");

        System.out.println("\n--- Another Example ---");

        numToExamine = 24;
        remainder = numToExamine % 2;
        System.out.println("The number to examine is: " + numToExamine);
        System.out.println(numToExamine + " % 2 = " + remainder);
        System.out.println("A result of 0 indicates EVEN, a result of 1 indicates ODD.");
        System.out.println("Therefore, the number " + numToExamine + " is EVEN.");
    }
}
