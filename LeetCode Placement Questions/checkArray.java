package Array2ndSeries;

public class checkArray {
    public static void main(String[]args){
        int[]arr = {10,20,30,15,25};
        boolean sorted = true;
        for(int i = 0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                sorted = false;
                break;
            }
        }
        if(sorted){
            System.out.println("Array is sorted");
        }
        else{
            System.out.println("Array is not sorted");
        }
    }
}
