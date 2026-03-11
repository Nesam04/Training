public class TargetSum {
    public static void main(String[] args) {

        int[] arr = {10,20,70,60,100,120,30};
        int target = 150;

        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){

                if(arr[i] + arr[j] == target){
                    System.out.println(arr[i] + " + " + arr[j]);
                }
            }
        }
    }
}