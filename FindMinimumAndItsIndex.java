public class FindMinimumAndItsIndex {
    public static void main(String[] args) {
        int [] a = {1,2,3,4,5,6,7} ;
        int minValue = a[0];
        int minIndex = 0;
        for ( int i = 0; i < a.length; i ++ ) {
            if ( a[i] < minValue) {
                minValue= a[i];
                minIndex = i;
            }
        }
        System.out.println("Smallest value: " + minValue);
        System.out.println("Index of the smallest value: " + minIndex);
    }
}
