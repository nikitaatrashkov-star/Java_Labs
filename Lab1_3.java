public class Lab1_3 {
    public static void main(String[] args) {
        int n = 10;

        int a = 1;
        int b = 1;

        System.out.print(a + " " + b + " ");

        for (int i = 3; i <= n; i++) {
            int c = a + b;
            System.out.print(c + " ");
            a = b;
            b = c;
        }
        System.out.println();
    }
}
