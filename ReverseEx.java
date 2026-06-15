public class ReverseEx
{
    public static void main(String[] args)
    {
        int a[]={1,2,3,4,5};
        int start=0;
        int end=a.length-1;
        while(start<end)
        {
           int temp=a[start];
           a[start]=a[end];
           a[end]=temp;
           end--;
           start++;
        }
        System.out.println("Reverse list:");
        for(int i:a)
        {
            System.out.println(i);
        }

    }
}
