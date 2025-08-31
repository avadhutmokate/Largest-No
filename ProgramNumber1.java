import java.util.Scanner;
class ProgramNumber1
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter a num1 : ");
        int a = sc.nextInt();
        System.out.println("Enter a num2 : ");
        int b = sc.nextInt();
        System.out.println("Enter a num3 : ");
        int c = sc.nextInt();

        int largest =
        (a > b)?
        (a > c ? a : c ):
        (b > c ? b : c );
        System.out.printf("Largest number among (%d, %d, %d ) is : %d" , a,b,c,largest);
        
    
    }
}