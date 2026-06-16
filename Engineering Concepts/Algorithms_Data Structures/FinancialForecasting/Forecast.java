public class Forecast {

    // Recursive function to calculate future value
    public static double forecast(double value, double growthRate, int years) {

        // base case
        if (years == 0) {
            return value;
        }

        // recursive case
        return forecast(value * (1 + growthRate), growthRate, years - 1);
    }

    public static void main(String[] args) {

        double initialValue = 10000;   // starting amount
        double growthRate = 0.10;      // 10% growth
        int years = 5;

        double result = forecast(initialValue, growthRate, years);

        System.out.println("Initial Value: " + initialValue);
        System.out.println("Growth Rate: " + (growthRate * 100) + "%");
        System.out.println("Years: " + years);
        System.out.println("Forecasted Value: " + result);
    }
}