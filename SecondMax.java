import java.util.*;
public class SecondMax
{
    public static void main(String[] args) {
        int a[]={9,3,5,4};
        int MaxIndex=0;

         for(int i=0;i<a.length-1;i++)
         {
             if(a[i]>=a[MaxIndex])
             {
                 MaxIndex=i;
             }

         }
        int MaxElement=a[MaxIndex];

        a[MaxIndex]=0;
        int SecondMax=a[0];
        for(int i=0;i<a.length-1;i++)
        {
            if(a[i]>=SecondMax)
            {
                SecondMax=a[i];
            }
        }
        System.out.println("Max Element="+MaxElement);
        System.out.println("SecondMax Element="+SecondMax);

    }

}
