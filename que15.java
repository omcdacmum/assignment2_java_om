class CurrencyConverter {

    // Convert INR to USD
    void convert(double inr) {
        double usdRate = 0.012; // Example rate: 1 INR = 0.012 USD
        double usd = inr * usdRate;
        System.out.println(inr + " INR = " + usd + " USD");
    }

    // Convert INR to EUR
    void convert(double inr, String toCurrency) {
        if (toCurrency.equalsIgnoreCase("EUR")) {
            double eurRate = 0.011; // Example rate: 1 INR = 0.011 EUR
            double eur = inr * eurRate;
            System.out.println(inr + " INR = " + eur + " EUR");
        } else {
            System.out.println("Unsupported currency: " + toCurrency);
        }
    }

    // Convert INR to GBP
    void convert(double inr, String toCurrency, boolean verbose) {
        if (toCurrency.equalsIgnoreCase("GBP")) {
            double gbpRate = 0.0095; // Example rate: 1 INR = 0.0095 GBP
            double gbp = inr * gbpRate;
            if (verbose) {
                System.out.println("Converting " + inr + " INR to GBP...");
            }
            System.out.println(inr + " INR = " + gbp + " GBP");
        } else {
            System.out.println("Unsupported currency: " + toCurrency);
        }
    }
}
