public class ReversefromPosition {
    public static void main(String[]args){
        int arr[] = {87,4,57,5,51,857512,121,21};
        int  k = 1;
        int j = arr.length-1;
        int newArr [] = new int [j];
    
        for(int i  = 0; i< j;i ++){
            newArr[(i+k)%j] = arr[i];


        }
        for(int num : newArr){
            System.out.println(num);
        }
    }

    
}
