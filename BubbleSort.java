import java.util.Arrays;

public final class BubbleSort {
    private BubbleSort() {
    }

    public static void sort(double[] values) {
        for (int end = values.length - 1; end > 0; end--) {
            boolean swapped = false;
            for (int index = 1; index <= end; index++) {
                if (Double.compare(values[index - 1], values[index]) > 0) {
                    double previous = values[index - 1];
                    values[index - 1] = values[index];
                    values[index] = previous;
                    swapped = true;
                }
            }
            if (!swapped) {
                return;
            }
        }
    }

    public static void main(String[] args) {
        double[] values = args.length == 0
                ? new double[] { 7.5, -2, 3, 3, 0 }
                : Arrays.stream(args).mapToDouble(Double::parseDouble).toArray();
        sort(values);
        System.out.println(Arrays.toString(values));
    }
}
