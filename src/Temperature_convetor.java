public class Temperature_convetor{
    public static void main(String[] args) {

        double celsius = -300;
        double fahrenheit;

        if (celsius < -273.15) {
            System.out.println("Warning: " + celsius + "°C is below absolute zero!");
        } else {
            fahrenheit = (celsius * 9.0 / 5) + 32;
            System.out.println(celsius + "°C is " + fahrenheit + "°F");
        }

        // Loop for multiple temperatures
        for (int temp = 0; temp <= 100; temp += 10) {
            fahrenheit = (temp * 9.0 / 5) + 32;
            System.out.println(temp + "°C is " + fahrenheit + "°F");
        }
    }
}