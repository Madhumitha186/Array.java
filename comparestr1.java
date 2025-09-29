import java.util.Scanner;
class demo{
    public static void main(String args[])
    {
        Scanner scan=new Scanner(System.in);
        String Maghana=scan.nextLine();
        if(Maghana.equals("dead"))
        {
            System.out.println("Surya meets Ramya");
        }
        else{
            System.out.println("Surya weds Maghana");
        }
    }
}