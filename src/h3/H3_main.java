package h3;

public class H3_main {
    public static boolean compareArraysVal(int[] a, int[] b) {
        if (a.length != b.length) return false;

        boolean[] mask = new boolean[b.length];

        for (int i = 0; i < a.length; i++) {
            boolean found = false;
            for (int j = 0; j < b.length; j++) {
                if (!mask[j] && b[j] == a[i]) {
                    found = true;
                    mask[j] = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 4};
        int[] c = {1, 3, 2};
        int[] d = {1, 2};
        int[] e = {1, 2, 3};
        int[] f = {1, 1, 2};

        int[][] arrays = {a, b, c, d, e};
        for (int i = 0; i < arrays.length; i++) {
            for (int j = 0; j < arrays.length; j++) {
                if (!compareArraysVal(arrays[i], arrays[j])) {
                    continue;
                }
                System.out.print("compareArrays(");
                System.out.print((char) ('a' + i));
                System.out.print(", ");
                System.out.print((char) ('a' + j));
                System.out.println(") == true");
            }
        }
    }
}
