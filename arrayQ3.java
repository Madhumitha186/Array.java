import java.util.Scanner;

class demo{
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);

        int[] marks = new int[5];
        
        for (int i=0;i<=4;i++){

        marks[i] = scan.nextInt();
        }
        for(int i=0;i<5;i++)
        {
        System.out.println(marks[i]);
        //System.out.println(marks[1]);
        //System.out.println(marks[2]);
        //System.out.println(marks[3]);
        //System.out.println(marks[4]);

        }

    }
}