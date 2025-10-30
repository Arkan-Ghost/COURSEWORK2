package Package1;

public class Country {
    private static int counter = 2021;
    private int countryCode;
    private String countryName;
    private double population;

    {
        countryCode = counter++;
        countryName = "Zambia";
    }
    
    public Country(String countryName, double population) {
        if (population < 0) {
            throw new IllegalArgumentException("Population cannot be negative");
        }
        this.countryName = countryName;
        this.population = population;
    }

    public int getCountryCode() {
        return countryCode;
    }
    public String getCountryName() {
        return countryName;
    }
    public double getPopulation() {
        return population;
    }
}