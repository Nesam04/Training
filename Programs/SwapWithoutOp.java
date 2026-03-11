public class SwapWithoutOp {
    public static void main(String[] args) {

        int a = 10;
        int b = 20;

        int[] arr = {a, b};

        a = arr[1];
        b = arr[0];

        System.out.println(a + " " + b);
    }
}
