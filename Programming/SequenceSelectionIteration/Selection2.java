import java.util.*;

class Selection2
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        int No = 0;

        System.out.println("Enter Your Age : ");
        No = sobj.nextInt();

        if(No >= 18)
        {
            System.out.println("You are allowed to enter");
        }
        else
        {
            System.out.println("You are Not allowed");
        }
    }
}