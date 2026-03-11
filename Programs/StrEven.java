public class StrEven {
    public static void main(String[] args) {
        String s = "Java String to Print Even Words";
        for(String word : s.split(" ")) {
            if(word.length() % 2 == 0)
                System.out.println(word);
        }
    }
}