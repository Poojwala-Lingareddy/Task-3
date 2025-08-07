//Write a Java Program that to swap 2 Given arrays ?
class swap{
    public static void main(String[] args) {
        int arr1[] = {10,20,30,40};
        int arr2[] = {15,25,35,45};
        int temp[] = arr1;
        arr1 = arr2;
        arr2 = temp;
        System.out.print("Elements of Array1: ");
        for(int i:arr1){
            System.out.print(i+" ");
        }
        System.out.println(" ");
        System.out.print("Elements of Array2: ");
        for(int i:arr2){
            System.out.print(i+" ");
        }
    }
}