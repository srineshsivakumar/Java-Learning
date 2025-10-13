import java.util.*;
// creating custom exemption here
class NotvalidExeption extends Exception
{
    // create contuctor to get input from notvalidexpetion in string
    public NotvalidExeption(String s)
    {
        // send e to Parent catch notvalidexpection
        super(s);
    }
 
}
public class CustomExpection {
    public static void main(String[] args)
     {
        Scanner sc = new Scanner(System.in);

        try
        {
            int age = sc.nextInt();
            if(age<18)
            {
                throw new NotvalidExeption("above 18");
            }
        }
        catch(NotvalidExeption e)
        {
            System.out.println(e);

        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
// if it true not problem 
// it age is 13 it will give notvalid error
//are something error it will manage = expecton e