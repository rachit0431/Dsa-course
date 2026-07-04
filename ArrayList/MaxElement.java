package ArrayList;

public class MaxElement {
    static void main(String[] args) {
        int[] arr = {-1,90,3,4,5};

        System.out.print(max(arr));
    }

    public static int max(int[] arr){

        if(arr.length == 0){
            System.out.println("array should have at least one element");
        }

        int max= Integer.MIN_VALUE;
        for (int i = 0; i <arr.length; i++) {
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }

}
