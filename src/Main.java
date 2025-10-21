/**
 * Purpose: Conversion of Currencies
 *
 * @ author SaxbyMod
 * @ version 1.0.0 - Date 8/28/2025
 */

public class Main
{
    // Exchange Rates got from https://www.exchangerate.com/ on 8/28/2025, utilizing 8/27/2025.

    // These Handle the Conversions
    public static Float ConvertToEuro (double AmountUS) {
        float euroExchangeRate = 0.861442f;
        return (float) AmountUS / euroExchangeRate;
    }

    public static Float ConvertToPeso (double AmountUS) {
        float pesoExchangeRate = 18.73036f;
        return (float) AmountUS * pesoExchangeRate;
    }

    public static Float ConvertToCAD (double AmountUS) {
        float cadExchangeRate = 1.384806f;
        return (float) AmountUS * cadExchangeRate;
    }
    public static Float ConvertToReal (double AmountUS) {
        float realExchangeRate = 5.418212f;
        return (float) AmountUS * realExchangeRate;
    }

    // Handles th basic math
    public static Float Math (double CurrentValue, double SpentValue) {
        return (float) CurrentValue - (float) SpentValue;
    }

    public static Float HowManyItemsArePurchasable (double totalSpendngBudget, double Cost)
    {
        return (float) totalSpendngBudget / (float) Cost;
    }

    public static Float HowMuchIsLeft (double ItemCount, double Cost, double Budget)
    {
        double Price = ItemCount * Cost;
        return (float) Budget - (float) Price;
    }

    // Handles converting back to USD
    public static Float ConvertToUSD (double Value, String type) {
        float euroExchangeRate = 0.861442f;
        float pesoExchangeRate = 18.73036f;
        float cadExchangeRate = 1.384806f;
        float realExchangeRate = 5.418212f;
        float currentValue = 0.0f;
        if (type.equals("EURO")) {
            return (float) Value * euroExchangeRate;
        }
        if (type.equals("PESO")) {
            return (float) Value / pesoExchangeRate;
        }
        if (type.equals("CAD")) {
            return (float) Value / cadExchangeRate;
        }
        if (type.equals("REAL")) {
            return (float) Value / realExchangeRate;
        }
        return currentValue;
    }

    public static void main(String [ ] args)
    {
        //Declare and initialize local variables
        double startingUSDollars = 500.0;
        double pesosSpent = 1800.25;

        // Message to user stating purpose
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("This program converts an amount of money");
        System.out.println("from a specific country into the equivalent");
        System.out.println("currency of another country given the current");
        System.out.println("exchange rate.");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println();

        // Conversion
        // code goes below here
        double currentPeso = ConvertToPeso(startingUSDollars);
        currentPeso = Math(currentPeso, pesosSpent);
        double returnedToUs = ConvertToUSD(currentPeso, "PESO");
        System.out.println("After spending " + pesosSpent + " in Mexico, the USD value is now " + returnedToUs);

        // Trip
        System.out.println("Lets start over with a better trip budget and trip.");
        startingUSDollars = 1000.0;
        // Europia
        double currentEuro = ConvertToEuro(startingUSDollars);
        currentEuro = Math(currentEuro, 125.0);
        returnedToUs = ConvertToUSD(currentEuro, "EURO");
        System.out.println("After spending " + 125.0 + " in Italy & Germany, the USD value is now " + returnedToUs);
        // Cadandia
        double currentCad = ConvertToCAD(returnedToUs);
        currentCad = Math(currentCad, 250.0);
        returnedToUs = ConvertToUSD(currentCad, "CAD");
        System.out.println("After spending " + 250.0 + " in Canada, the USD value is now " + returnedToUs);
        // Brazilia
        double currentReal = ConvertToReal(returnedToUs);
        currentReal = Math(currentReal, 600.0);
        returnedToUs = ConvertToUSD(currentReal, "REAL");
        System.out.println("After spending " + 600.0 + " in Brazil, the USD value is now " + returnedToUs);
        System.out.println();

        // Complete the code below for Souvenir Purchases
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Souvenir Purchases");
        System.out.println(" (all values in US Dollars) ");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        System.out.println("Setting StartingUS to 6500$");

        startingUSDollars = 6500.0;
        //Calculations for Souvenir #1
        int costItem1 = 12;  						//cost per item of first souvenir
        int budget1 = 100;   						//budget for first item
        int totalItems1 = (int) (double) HowManyItemsArePurchasable(budget1, costItem1); 		//how many items can be purchased
        int fundsRemaining1 = (int)(double) HowMuchIsLeft(totalItems1, costItem1, startingUSDollars);  //how much of the budget is left

        System.out.println("Item 1");
        System.out.println("   Cost per item: $" + costItem1 );
        System.out.println("   Budget: $"+ budget1);
        System.out.println("   Total items purchased: " +  totalItems1);
        System.out.println("   Funds remaining: $"  +  fundsRemaining1);
        System.out.println();

        //Calculations for Souvenir #2
        double costItem2 = 29.99;  						//cost per item of second souvenir
        int budget2 = 500;   							//budget for second item
        int totalItems2 = (int) (double) HowManyItemsArePurchasable(budget2, costItem2); 	//how many items can be purchased
        double fundsRemaining2 = HowMuchIsLeft(totalItems2, costItem2, fundsRemaining1);  	//how much of the budget is left

        System.out.println("Item 2");
        System.out.println("   Cost per item: $" + costItem2 );
        System.out.println("   Budget: $"+ budget2);
        System.out.println("   Total items purchased: " +  totalItems2);
        System.out.println("   Funds remaining: $"  +  fundsRemaining2);

    } // end of main method
} // end of class
