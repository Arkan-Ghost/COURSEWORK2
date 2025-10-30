package Package1;

public class Country {
    private static int counter = 2021;
    private int countryCode;
    private String countryName;
    private double population;

    {
        countryCode = counter++;
    }

    public Country(String countryName, double population) {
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