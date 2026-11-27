public class CopyEvenNumbers {
    public static void main(String[] args) {
        int[] a = {1, 8, 0, 5, 1, 9, 2, -10};
        int[] evenArray  = new int [a.length];
        int evenCount=0;
        for ( int num : a) {
            if (num % 2 == 0 ) {
                evenArray[evenCount] = num;
                evenCount++;

            }
        }
        System.out.println("Even numbers: ");
        for ( int i = 0;i<evenCount;i++) {
            System.out.print(evenArray[i]+ " ");
        }
    }
}
