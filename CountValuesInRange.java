import java.util.Scanner;

public class CountValuesInRange {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in) ;
        int count = 0;
        int [] a = new int[8];
        System.out.println("Enter 8 integers: ");
        for ( int i = 0; i < a.length; i ++ ) {
            System.out.println("Integer "+ (i+1) +" : ");
            a[i]=scanner.nextInt();
            if ( a[i] >= 10 && a[i]<=20) {
                count++;
            }
        }
        System.out.println("Count of integers between from 10 to 20"+count);
        scanner.close();

    }
}
