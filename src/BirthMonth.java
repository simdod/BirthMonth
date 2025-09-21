
import java.util.Scanner;
public class BirthMonth
{
    // Declare variables
    //num birthMonth

    // User prompt
    // OUTPUT "Enter your birth month (1 - 12): "
    // INPUT birthMonth

    // Conditionals
    // IF birthMonth >= 1 AND birthMonth <= 12 THEN
    // OUTPUT "Your birth month is: " + birthMonth
        // ELSE
    // OUTPUT "You entered an incorrect month value: " + birthMonth
    // END IF
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter your birth month (1-12): ");
        if(in.hasNextInt())
        {
            int month = in.nextInt();
            in.nextLine();

            if(month >= 1 && month <= 12 )
            {
                System.out.println("Your birth month is: " + month);
            }
            else
            {
                System.out.println("You entered an incorrect month value: " + month);

            }
        }
        else
        {
            String trash = in.nextLine();
            System.out.println("Invalid Input: " + trash );
        }
    }
}