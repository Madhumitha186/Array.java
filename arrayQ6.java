import java.util.Scanner;
class demo{
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        int[] table = new int[10];
    
        int num = scan.nextInt();
        for (int i=0;i<10;i++)
        {
            System.out.println(i+"*"+num+"="+i*num);
        }
    }

    
}