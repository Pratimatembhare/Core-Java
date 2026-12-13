package Array2ndSeries;

public class secondLargestElement {
   public static void main(String[]args){
    int[]arr = {10,20,5, 30, 15};
    int l = Integer.MIN_VALUE;
    int secondL = Integer.MIN_VALUE;
    for(int i = 0;i<arr.length;i++){
        if(arr[i]>l){
            secondL= l;
            l = arr[i];
        }
        else if(arr[i]<l && arr[i]>secondL){
            secondL = arr[i];
        }
    }
    if(secondL == Integer.MIN_VALUE){
        System.out.println("There is no second largest element");
    }
    else{
        System.out.println("Second Largest Element: " + secondL);
    }
   }
}
