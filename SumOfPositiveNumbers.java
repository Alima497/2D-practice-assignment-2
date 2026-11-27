public class SumOfPositiveNumbers {
    public static void main(String[] args) {
        int [] a = {-3, 6, 10, 1, 0, 3, 11, -9, 1, -100};
        int positiveSum = 0;
        for ( int i = 0; i < a.length; i += 2) {
        if ( a[i] > 0) {
                positiveSum += a[i];
            }
        }
        System.out.println("Sum of positive numbers: " + positiveSum);
    }
}
