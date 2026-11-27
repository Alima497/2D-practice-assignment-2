import java.util.Arrays;
public class Add5ToEveryElement {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6};
        for (int i = 0; i < a.length; i++) {
            a[i] += 5;
        }
            System.out.println(Arrays.toString(a));

    }
}