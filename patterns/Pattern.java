import java.util.Scanner;

class Pattern {

    public static void pattern_01(int n){
        for (int i= 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.err.print("* ");
            }
            System.err.println("");
        }
    }

    public static void main(String[] args) {
        Scanner lScanner = new Scanner(System.in);
        System.out.println("Enter the t:");
        int t = lScanner.nextInt();
        for (int i= 0; i < t; i++) {
             System.out.println("Enter the n:");
            int n = lScanner.nextInt();
            Pattern.pattern_01(n);
        }
    }
}