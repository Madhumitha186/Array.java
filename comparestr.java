import java.util.Scanner;
class demo{
    public static void main(String args[])
    {
        Scanner scan=new Scanner(System.in);
        String RCB=scan.nextLine();
        if(RCB.equals("Win"))
        {
            System.out.println("Ea sala cup namdhey");
        }
        else{
            System.out.println("No Cup");
        }
    }
}