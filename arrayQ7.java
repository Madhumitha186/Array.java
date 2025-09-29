import java.util.Scanner;
class demo{
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        int size = scan.nextInt();
        int[] marks = new int [size];

        for (int i=0;i<size;i++)
        {
            marks[i] = scan.nextInt();
        }

    }
}