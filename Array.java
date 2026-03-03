public class Array {
    public static void main(String[] args) {
        int Arr[]={10,20,30,40,50};
        System.out.println(Arr[3]);
        Arr[3]=90;
        System.out.println("The Array Elements are ");
        for(int i=0;i<Arr.length;i++){
            System.out.println(Arr[i]);
        }
    }
    
}
