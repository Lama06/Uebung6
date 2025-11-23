package h1;

public class H1_main {
    public static boolean isMirrorArray(int[] a, int[] b) {
        if (a.length != b.length) return false;

        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[b.length - 1 - i]) return false;
        }

        return true;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4};
        int[] b = {4, 3, 2, 1};
        int[] c = {2, 4, 6};
        int[] d = {6, 4, 9};

        int[][] arrays = {a, b, c, d};
        for (int i = 0; i < arrays.length; i++) {
            for (int j = 0; j < arrays.length; j++) {
                System.out.print("isArrayMirror(");
                System.out.print((char) ('a' + i));
                System.out.print(", ");
                System.out.print((char) ('a' + j));
                System.out.print(") == ");
                System.out.println(isMirrorArray(arrays[i], arrays[j]));
            }
        }
    }
}
