package decimaltobinaryconverter;

import java.util.Scanner;

public class TestClass 
{
    public static void main(String[] args) 
    {
        //object of the BinaryConverter class
        BinaryConverter converter = new BinaryConverter();
        
        //object to get the user inputs
        Scanner scan = new Scanner(System.in);
        
        System.out.print("Enter a positive integer : ");
        int number = scan.nextInt();
        scan.nextLine();
        
        //checking whether given number is positive or not and performing the given task only if the number is positive
        if(number<=0)
        {
            System.out.println("Enter only positive numbers");
        }
        
        else
        {
            converter.decimalToBinary(number);

            System.out.print("Binary conversion : ");
            converter.getBinaryNumber();
            System.out.println("\n");
            
        }    
        
    }
    
}
