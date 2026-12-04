public class arrayi{
    public static void main(String args[]){
        int[] x={1,2,3,4,5,6};
        for(int i=0;i<x.length;i++)
        {
   System.out.println(x[i]);
        }
        System.out.println("\t");
        for(int i=x.length-1;i>=0;i--)
        {
            System.out.println(x[i]);
        }
    }
}