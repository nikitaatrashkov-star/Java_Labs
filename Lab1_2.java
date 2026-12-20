public class Lab1_2 {
    public static void main(String[] args) {
        for (int i = args.length - 1; i >= 0; i--) {
            String str = args[i];
            for (int j = str.length() - 1; j >= 0; j--) {
                System.out.print(str.charAt(j));
            }
            System.out.print(" ");
        }
        System.out.println();
    }
}
