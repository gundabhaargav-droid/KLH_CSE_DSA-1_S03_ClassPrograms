public class arraysum{
    public static void main(String args[])
    {
        int[] y={1,2,3,394};
        int sum=0;
        double avg;
        for(int i=0;i<y.length;i++)
        {
            sum=sum+y[i];
        }
        avg=sum/y.length;
        System.out.println("sum="+sum);
        System.out.println("average="+avg);
    }
}