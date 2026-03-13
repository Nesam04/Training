import java.util.Scanner;

public class ArrayExample {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] arr = {10,20,30,40};

        System.out.print("Enter index: ");
        int index = sc.nextInt();

        try {
            System.out.println("Value: " + arr[index]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index does not exist!");
        }
    }
}