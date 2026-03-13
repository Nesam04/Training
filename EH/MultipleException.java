import java.util.Scanner;

public class MultipleException {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            int[] arr = {10,20,30};

            System.out.print("Enter index: ");
            int index = sc.nextInt();

            System.out.println("Value: " + arr[index]);

            int a = 10 / 0;
        }

        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index error!");
        }

        catch (ArithmeticException e) {
            System.out.println("Division by zero!");
        }

        catch (Exception e) {
            System.out.println("Some other exception occurred");
        }
    }
}