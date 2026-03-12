public class Main
{
    public static void main(String[] args)
    {
        int result = twoNumbers(5, 4, 3);
        System.out.println("The result is " + result + ".");
    }

    public static int twoNumbers(int valueA, int valueB, int valueC)
    {
        int sum = valueA + valueB;
        int multiply = sum * valueC;
        return multiply;
    }

    }
