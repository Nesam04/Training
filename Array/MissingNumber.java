public class MissingNumber {
    public static void main(String[] args) {

        int[] arr = {10,20,30,50,60};

        for(int i=0;i<arr.length-1;i++){

            if(arr[i+1] - arr[i] != 10){
                System.out.println("Missing = " + (arr[i] + 10));
            }
        }
    }
}