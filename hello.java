public class hello {
    public static int larger(int x,int y){
        if(x>y){
            return x;
        }
        else{
            return y;
        }
    }
    public static int FindMax(int[] arr){
        int currentMax=arr[0];
        for(int i:arr){
            if(currentMax<i){
                currentMax=i;
            }
        }
        return currentMax;
    }
    public static void main(String[] args){
        int arr[]=new int[]{1,5,3,6,7,8,3,1,5,7,9,0};
        int maxarr=FindMax(arr);
        System.out.println(maxarr);
    }
}