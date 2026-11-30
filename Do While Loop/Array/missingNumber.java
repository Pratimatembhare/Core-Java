public class missingNumber {
    public static void main(String[]args){
        int[]arr = {1,2,3,4};
        int n = arr.length+1;
        int totalSum = n*(n+1)/2;
        int actualSum = 0;
        for(int i = 0;i<arr.length;i++){
            actualSum = actualSum+arr[i];

        }
        int missing = totalSum - actualSum;
        System.out.println("missing number =" +missing);
    }
}
