public class ReverseString {
    public static void main(String[] args) {
        String string = "Code Crafters";
        char a[] = string.toCharArray();
        int start = 0;
        int end = a.length - 1;
        while (start < end) {
            char temp = a[start];
            a[start] = a[end];
            a[end] = temp;
            start++;
            end--;
        }
        String reversed = new String(a);
        System.out.println("Original: " + string);
        System.out.println("Reversed: " + reversed);
    }
}