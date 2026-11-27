public class EvenIndicies {
    public static void main(String[] args) {
        int [] a = {10,20,30,40,50,60,70,80};
        for ( int i = 0; i < a.length; i += 2 ) {
            System.out.println("Index: " + i + " " + a[i] );
        }

    }
    }