import java.util.Scanner;

class Pattern {

    public static void pattern_01(int n){
        for (int i= 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("* ");
            }
            System.out.println("");
        }
    }

    public static void pattern_02(int n){
        for (int i= 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println("");
        }
    }

    public static void pattern_03(int n){
        for (int i= 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(j+1+" ");
            }
            System.out.println("");
        }
    }

    public static void pattern_04(int n){
        for (int i= 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(i+1+" ");
            }
            System.out.println("");
        }
    }

    public static void pattern_05(int n){
        for (int i= 0; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                System.out.print("* ");
            }
            System.out.println("");
        }
    }

    public static void pattern_06(int n){
        for (int i= 0; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                System.out.print(j+1+" ");
            }
            System.out.println("");
        }
    }

    public static void pattern_07(int n){
        for (int i= 0; i < n; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                System.out.print(" ");
            }
            for (int k = 0; k < 2 * i + 1; k++) {
                System.out.print("*");
            }
            for (int m = 0; m < n - i - 1; m++) {
                System.out.print(" ");
            }
            System.out.println("");
        }
    }

    public static void pattern_08(int n){
        for (int i= 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            for (int k = 0; k < 2 * n - (2 * i + 1); k++) {
                System.out.print("*");
            }
            for (int m = 0; m < i; m++) {
                System.out.print(" ");
            }
            System.out.println("");
        }
    }

    public static void pattern_09(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < 2 * i + 1; j++) {
                System.out.print("*");
            }
            for (int j = 0; j < n - i - 1; j++) {
                System.out.print(" ");
            }
            System.out.println();
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < 2 * n - (2 * i + 1); j++) {
                System.out.print("*");
            }
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    public static void pattern_10(int n) {
        for (int i = 0; i < 2 * n - 1; i++) {
            int lStar = (i < n - 1) ? i + 1  : 2 * n - i - 1;
            for (int j =0; j < lStar; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void pattern_11(int n) {
        for (int i = 0; i < n; i++) {
            int lStar = (i % 2 == 0) ? 1  : 0;
            for (int j =0; j <= i; j++){
                System.out.print(lStar);
                lStar = 1 - lStar;
            }
            System.out.println();
        }
    }

    public static void pattern_12(int n) {
        for (int i = 0; i < n; i++) {
            for (int j =0; j <= i; j++){
                System.out.print(j+1);
            }
            for (int j = i + 1; j < 2 * n - i - 1; j++){
                System.out.print(" ");
            }   
            for (int j =i; j >= 0; j--){
                System.out.print(j+1);
            } 
            System.out.println();
        }
    }

    public static void pattern_12_b(int n) {
        int lSpace = 2 * (n - 1);
        for (int i = 0; i < n; i++) {
            for (int j =0; j <= i; j++){
                System.out.print(j+1);
            }
            for (int j = 0; j < lSpace; j++){
                System.out.print(" ");
            }   
            for (int j =i; j >= 0; j--){
                System.out.print(j+1);
            } 
            System.out.println();
            lSpace -= 2;
        }
    }

    public static void pattern_13(int n) {
        int lNum = 1;
        for (int i = 0; i < n; i++) {
            for (int j =0; j <= i; j++){
                System.out.print(lNum + " ");
                lNum += 1;
            }
            System.out.println();
        }
    }

    public static void pattern_14(int n) {
        for (int i = 0; i < n; i++) {
            for (char chr = 'A'; chr <= 'A' + i; chr++){
                System.out.print(chr);
            }
            System.out.println();
        }
    }

    public static void pattern_15(int n) {
        for (int i = 0; i < n; i++) {
            for (char chr = 'A'; chr <= 'A' + (n - i - 1); chr++){
                System.out.print(chr);
            }
            System.out.println();
        }
    }

    public static void pattern_16(int n) {
        for (int i = 0; i < n; i++) {
            char chr = (char) ('A' + i);
            for (int j =0; j <= i; j++){
                System.out.print(chr);
            }
            System.out.println();
        }
    }

    public static void pattern_17(int n) {
        for (int i = 0; i < n; i++) {
            for (int j =0; j < n - i - 1; j++){
                System.out.print(" ");
            }
            char lChar = 'A';
            int lBreakPoint = (2 *  i + 1) / 2;
            for (int j =0; j < 2 *  i + 1; j++){
                System.out.print(lChar);
                if (j < lBreakPoint)
                    lChar++;
                else
                    lChar--;
            }
            for (int j =0; j < n - i - 1; j++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    public static void pattern_18(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = i; j >= 0; j--){
                char lChar = (char) ('A'+ n - 1 - j);
                System.out.print(lChar + " ");
            }
            System.out.println();
        }
    }

     public static void pattern_19(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i; j++){
                System.out.print("*");
            }
            for (int j = 0; j < 2 * i; j++){
                System.out.print(" ");
            }
            for (int j = 0; j < n - i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++){
                System.out.print("*");
            }
            for (int j = 0; j < 2 * (n - i - 1); j++){
                System.out.print(" ");
            }
            for (int j = 0; j <= i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void pattern_19_b(int n) {
        int lSpace = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i; j++){
                System.out.print("*");
            }
            for (int j = 0; j < lSpace; j++){
                System.out.print(" ");
            }
            for (int j = 0; j < n - i; j++){
                System.out.print("*");
            }
            System.out.println();
            lSpace += 2;
        }
        lSpace = 2 * n -2;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++){
                System.out.print("*");
            }
            for (int j = 0; j < lSpace; j++){
                System.out.print(" ");
            }
            for (int j = 0; j <= i; j++){
                System.out.print("*");
            }
            System.out.println();
            lSpace -= 2;
        }
    }

    public static void pattern_20(int n) {
        int lSpace = 2 * n - 2;
        for (int i = 0; i < 2 * n - 1; i++) {
            int lStar = (i < n - 1) ? i + 1 : 2 * n - i - 1;
            for (int j = 0; j < lStar; j++){
                System.out.print("*");
            }
            for (int j = 0; j < lSpace; j++){
                System.out.print(" ");
            }
            for (int j = 0; j < lStar; j++){
                System.out.print("*");
            }
            System.out.println();
            if (i < n - 1) {
                lSpace -= 2;
            }
            else {
                lSpace += 2;
            }
        }
    }

    public static void pattern_21(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++){
                if (i == 0 || i == n -1 || j == 0 || j == n -1)
                    System.out.print("*");
                else
                   System.out.print(" "); 
            }
            System.out.println();
        }
    }

    public static void pattern_22(int n) {
        for (int i = 0; i < 2 * n - 1; i++) {
            for (int j = 0; j < 2 * n - 1; j++){
                int lTop = i;
                int lLeft = j;
                int lRight = (2 * n - 2) - j;
                int lBottom = (2 * n - 2) - i;
                int lDistance = n - Math.min(Math.min(lTop, lLeft), Math.min(lRight, lBottom));
                System.out.print(lDistance + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner lScanner = new Scanner(System.in);
        System.out.println("Enter the t:");
        int t = lScanner.nextInt();
        for (int i= 0; i < t; i++) {
             System.out.println("Enter the n:");
            int n = lScanner.nextInt();
            //Pattern.pattern_01(n);
            //Pattern.pattern_02(n);
            //Pattern.pattern_03(n);
            //Pattern.pattern_04(n);
            //Pattern.pattern_05(n);
            //Pattern.pattern_06(n);
            //Pattern.pattern_07(n);
            //Pattern.pattern_08(n);
            //Pattern.pattern_09(n);
            //Pattern.pattern_10(n);
            //Pattern.pattern_11(n);
            //Pattern.pattern_12(n);
            //Pattern.pattern_12_b(n);
            //Pattern.pattern_13(n);
            //Pattern.pattern_14(n);
            //Pattern.pattern_15(n);
            //Pattern.pattern_16(n);
            //Pattern.pattern_17(n);
            //Pattern.pattern_18(n);
            //Pattern.pattern_19(n);
            //Pattern.pattern_19_b(n);
            //Pattern.pattern_20(n);
            //Pattern.pattern_21(n);
            Pattern.pattern_22(n);
        }
    }
}