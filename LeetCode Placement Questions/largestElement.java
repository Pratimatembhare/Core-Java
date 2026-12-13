package Array2ndSeries;

public class largestElement {
    public static void main(String[]args){
        int[] arr = {10,25,5,40,15};
        int l = arr[0];
        for(int i = 1;i<arr.length;i++){
            if(arr[i]>l){
                l = arr[i];
            }
        }
        System.out.println("Largest Element: " + l);
    }
}
