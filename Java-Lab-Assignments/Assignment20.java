// Q20. Generic method findMaximum() for an array of comparable elements.
public class Assignment20 {

    static <T extends Comparable<T>> T findMaximum(T[] arr) {
        T max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].compareTo(max) > 0) {
                max = arr[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        Integer[] ints = {12, 45, 7, 89, 23};
        Double[] doubles = {3.5, 9.75, 1.2, 6.8};
        String[] strings = {"apple", "mango", "banana", "zebra", "orange"};

        System.out.println("Maximum integer : " + findMaximum(ints));
        System.out.println("Maximum double  : " + findMaximum(doubles));
        System.out.println("Maximum string  : " + findMaximum(strings));
    }
}
