import java.util.*;

public class HashSetExample {
    public static void main(String[] args) {
        
        HashSet<String> s = new HashSet<>();

        s.add("Nesamani");
        s.add("Hello");
        s.add("Hello");   

        System.out.println(s);

        for(String name : s){
            System.out.println(name);
        }
    }
}