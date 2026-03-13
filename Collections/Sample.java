import java.util.ArrayList;

public class Sample {
    public static void main(String[] args) {
        ArrayList<Integer>  arr = new ArrayList<>();

        arr.add(5);
        arr.add(6);
        arr.add(7);

        System.out.println(arr);

        arr.add(0,4);
        arr.remove(0);
    }
}
