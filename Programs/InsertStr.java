public class InsertStr {
     public static void main(String[] args) {
        String main = "Hello World";
        String insert = "Java ";
        String result = main.substring(0,6) + insert + main.substring(6);
        System.out.println(result);
    }
}
