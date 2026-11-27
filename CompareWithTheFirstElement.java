public class CompareWithTheFirstElement {
    public static void main(String[] args) {
    int [] a = {1, 9, 0, -3, 1, 9, 2, -10};
    int count = 0;
        for ( int i = 0; i < a.length; i ++ ) {
            if ( a[i] > a[0]) {
                count++;
            }
        }
        System.out.println("Count of integers which are greater than the first element: " + count);

    }
}
