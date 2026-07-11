//Class CtoFTableDisplay
//  main()
//      output table header with Celsius and Fahrenheit columns
//      for celsius from -100 to 100
//          fahrenheit = CtoF(celsius)
//          output celsius and fahrenheit in formatted table row
//      return
//
//  CtoF(double Celsius)
//      fahrenheit = (Celsius * 9.0/5.0) + 32
//      return fahrenheit
//EndClass

public class CtoFTableDisplay
{
    public static void main(String[] args)
    {
        // Display table header
        System.out.println("Celsius to Fahrenheit Conversion Table");
        System.out.println("=====================================");
        System.out.printf("%10s | %10s\n", "Celsius", "Fahrenheit");
        System.out.println("----------+----------");

        // Loop from -100 to 100 degrees Celsius
        for (int celsius = -100; celsius <= 100; celsius++)
        {
            double fahrenheit = CtoF(celsius);
            System.out.printf("%10d | %10.2f\n", celsius, fahrenheit);
        }
    }

    /**
     * Converts a Celsius temperature to Fahrenheit.
     *
     * @param Celsius the temperature in Celsius
     * @return the equivalent temperature in Fahrenheit
     */
    public static double CtoF(double Celsius)
    {
        double fahrenheit = (Celsius * 9.0 / 5.0) + 32;
        return fahrenheit;
    }
}

