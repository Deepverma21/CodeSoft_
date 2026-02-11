import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class CurrencyConverter {

    public static double getExchangeRate(String base, String target) {
    try {
        String apiUrl = "https://open.er-api.com/v6/latest/" + base;
        URL url = new URL(apiUrl);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(connection.getInputStream()));

        StringBuilder response = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            response.append(line);
        }

        reader.close();

        String data = response.toString();

        String searchKey = "\"" + target + "\":";
        int index = data.indexOf(searchKey);

        if (index == -1) {
            return -1;
        }

        int start = index + searchKey.length();
        int end = data.indexOf(",", start);

        if (end == -1) {
            end = data.indexOf("}", start);
        }

        String rateValue = data.substring(start, end);
        return Double.parseDouble(rateValue);

    } catch (Exception e) {
        return -1;
    }
}


    public static String getSymbol(String currency) {
    switch (currency) {
        case "USD": return "$";
        case "INR": return "Rs ";
        case "EUR": return "€";
        case "GBP": return "£";
        case "JPY": return "¥";
        default: return "";
    }
}


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("---- Currency Converter ----");

        System.out.print("Enter base currency (USD, INR, EUR, GBP, JPY): ");
        String base = scanner.nextLine().toUpperCase();

        System.out.print("Enter target currency (USD, INR, EUR, GBP, JPY): ");
        String target = scanner.nextLine().toUpperCase();

        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();

        double rate = getExchangeRate(base, target);

        if (rate == -1) {
            System.out.println("Conversion failed. Check currency code.");
        } else {
            double result = amount * rate;
            System.out.println("Converted Amount: " + getSymbol(target) + result + " " + target);
        }

        scanner.close();
    }
}
