package decimaltobinaryconverter;

public class BinaryConverter 
{
    int size=0;
    Stack stackToBinary = new Stack(16); //To store upto 16 binary digits
    
    //method to convert the number into binary
    public void decimalToBinary(int number)
    {
        while (number != 0)
        {
            int remainder = number % 2;
            stackToBinary.push(remainder);
            size++;
            number /= 2;
            
        }
    }
    
    //method to display the converted number
    public void getBinaryNumber()
    {
        while(!stackToBinary.isEmpty())
        {
            System.out.print(stackToBinary.pop());
        }
    }
}
