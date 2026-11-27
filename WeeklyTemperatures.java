
public class WeeklyTemperatures {
    public static void main(String[] args) {
        int[] a = {18,20,22,19,21,24,16};
        int sum = 0;
        for (  int num :  a) {
            sum += num;
        }
            double average = (double) sum / a.length;
            int count = 0;
            for (int num: a) {
                if (num > average) {
                    count++;
                }
            }

            System.out.println("Average temperature - " + average);
            System.out.println("Above: " + count);

        }

}
