public class CountZerosInAMatrix {
    public static void main(String[] args) {
        int[][] a = {
                {0, 9, 100},
                {5, -8, 1},
                {0, 4, 3}
        };
        int zerosCount = 0;
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                if (a[i][j] == 0) {
                    zerosCount++;
                }
            }
        }
        System.out.println("Zeros : " + zerosCount);
    }
}