public class Dimension {
    public static void main(String[] args) {
        int Arr[][]={{10,20,30,40},{40,50,60}};
        System.out.println(Arr[0][1]);
        Arr[0][2]=90;
        System.out.println("The Array Elements are ");
        for(int i=0;i<Arr.length;i++){
            for(int j=0;j<Arr[i].length;j++){
            System.out.print(Arr[i][j]+" ");
        }
        System.out.println();
    }
    }
}
