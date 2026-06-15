import java.util.*;
public class SecondMin
{
    public static void main(String[] args) {
        int a[]={4,1,3,8};
        int MinIndex=0;

        for(int i=0;i<a.length-1;i++)
        {
            if(a[i]<=a[MinIndex])
            {
                MinIndex=i;
            }

        }
        int MinElement=a[MinIndex];

        a[MinIndex]=0;
        int SecondMin=a[0];
        for(int i=0;i<a.length-1;i++)
        {
            if(a[i]<a[MinIndex]){
                if(a[i]<SecondMin) {
                    SecondMin = a[i];
                }
            }
        }
        System.out.println("Min Element="+MinElement);
        System.out.println("SecondMin Element="+SecondMin);

    }

}

