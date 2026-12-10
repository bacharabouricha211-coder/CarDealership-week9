package org.example;

/**
 * Represents a standard vehicle in the car dealership inventory.
 */
public class Vehicle implements VehicleInterface, Comparable<Vehicle> {

    /**
     * Supported fuel types for vehicles.
     */
    public enum FuelType { PETROL, DIESEL, HYBRID }

    private static long nextId = 0;
    private final long id = ++nextId;

    private String brand;
    private String model;
    private double basePrice;
    private int age;
    private double km;
    private FuelType fuelType;

    /**
     * Constructs a new {@code Vehicle} with the specified attributes.
     *
     * @param brand     the manufacturer brand
     * @param model     the vehicle model name
     * @param basePrice the initial base price
     * @param age       the age of the vehicle in years
     * @param km        the total mileage in kilometers
     * @param fuelType  the fuel type of the vehicle
     */
    public Vehicle(String brand, String model, double basePrice,
                   int age, double km, FuelType fuelType) {
        Dealership.LOGGER.info("Creating Vehicle: " + brand + " " + model);
        this.brand = brand;
        this.model = model;
        this.basePrice = basePrice;
        this.age = age;
        this.km = km;
        this.fuelType = fuelType;
    }

    /**
     * Returns the brand of the vehicle.
     *
     * @return the vehicle brand
     */
    public String getBrand() {
        Dealership.LOGGER.info("getBrand() called for vehicle id=" + id);
        return brand;
    }

    /**
     * Sets the brand of the vehicle.
     *
     * @param brand the new brand name
     */
    public void setBrand(String brand) {
        Dealership.LOGGER.info("setBrand() called with brand=" + brand);
        this.brand = brand;
    }

    /**
     * Returns the model of the vehicle.
     *
     * @return the vehicle model
     */
    public String getModel() {
        Dealership.LOGGER.info("getModel() called for vehicle id=" + id);
        return model;
    }

    /**
     * Sets the model of the vehicle.
     *
     * @param model the new model name
     */
    public void setModel(String model) {
        Dealership.LOGGER.info("setModel() called with model=" + model);
        this.model = model;
    }

    /**
     * Returns the base price of the vehicle.
     *
     * @return the base price
     */
    public double getBasePrice() {
        Dealership.LOGGER.info("getBasePrice() called for vehicle id=" + id);
        return basePrice;
    }

    /**
     * Sets the base price of the vehicle.
     *
     * @param basePrice the new base price
     */
    public void setBasePrice(double basePrice) {
        Dealership.LOGGER.info("setBasePrice() called with basePrice=" + basePrice);
        this.basePrice = basePrice;
    }

    /**
     * Returns the age of the vehicle in years.
     *
     * @return the vehicle age
     */
    public int getAge() {
        Dealership.LOGGER.info("getAge() called for vehicle id=" + id);
        return age;
    }

    /**
     * Sets the age of the vehicle in years.
     *
     * @param age the new age
     */
    public void setAge(int age) {
        Dealership.LOGGER.info("setAge() called with age=" + age);
        this.age = age;
    }

    /**
     * Returns the total mileage of the vehicle in kilometers.
     *
     * @return the mileage in kilometers
     */
    public double getKm() {
        Dealership.LOGGER.info("getKm() called for vehicle id=" + id);
        return km;
    }

    /**
     * Sets the total mileage of the vehicle in kilometers.
     *
     * @param km the new mileage in kilometers
     */
    public void setKm(double km) {
        Dealership.LOGGER.info("setKm() called with km=" + km);
        this.km = km;
    }

    /**
     * Returns the fuel type of the vehicle.
     *
     * @return the fuel type
     */
    public FuelType getFuelType() {
        Dealership.LOGGER.info("getFuelType() called for vehicle id=" + id);
        return fuelType;
    }

    /**
     * Sets the fuel type of the vehicle.
     *
     * @param fuelType the new fuel type
     */
    public void setFuelType(FuelType fuelType) {
        Dealership.LOGGER.info("setFuelType() called with fuelType=" + fuelType);
        this.fuelType = fuelType;
    }

    /**
     * Applies a percentage discount to the vehicle's base price.
     *
     * @param percentage the discount percentage (must be between 0 and 100)
     * @throws IllegalArgumentException if {@code percentage} is outside 0..100
     */
    @Override
    public void applyDiscount(int percentage) {
        Dealership.LOGGER.info("applyDiscount(" + percentage + ") called for " + brand + " " + model);
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Discount must be 0..100");
        }
        basePrice *= (100 - percentage) / 100.0;
    }

    /**
     * Calculates the final price accounting for age depreciation and fuel type multipliers.
     *
     * @return the final selling price rounded to the nearest integer
     */
    @Override
    public int getFinalPrice() {
        Dealership.LOGGER.info("getFinalPrice() called for " + brand + " " + model);
        double price = Math.max(200_000, basePrice - age * 150_000);
        if (fuelType == FuelType.HYBRID) {
            price *= 1.15;
        } else if (fuelType == FuelType.DIESEL) {
            price *= 1.05;
        }
        return (int) Math.round(price);
    }

    /**
     * Calculates the average kilometers driven per year.
     *
     * @return average annual mileage (or total {@code km} if {@code age} is 0)
     */
    @Override
    public double averageKmPerYear() {
        Dealership.LOGGER.info("averageKmPerYear() called for " + brand + " " + model);
        return age == 0 ? km : km / age;
    }

    /**
     * Compares this vehicle to another by final price, breaking ties using vehicle ID.
     *
     * @param other the other vehicle to compare to
     * @return a negative integer, zero, or a positive integer as this vehicle is less than,
     *         equal to, or greater than the specified vehicle
     */
    @Override
    public int compareTo(Vehicle other) {
        Dealership.LOGGER.info("compareTo() called comparing " + brand + " " + model
                + " with " + other.brand + " " + other.model);
        int byPrice = Integer.compare(getFinalPrice(), other.getFinalPrice());
        return byPrice != 0 ? byPrice : Long.compare(id, other.id);
    }

    /**
     * Returns a formatted summary of the vehicle's details.
     *
     * @return a string describing the vehicle
     */
    @Override
    public String toString() {
        Dealership.LOGGER.info("toString() called for " + brand + " " + model);
        StringBuilder text = new StringBuilder();
        text.append(brand).append(' ').append(model);
        text.append(" | basePrice=").append(basePrice);
        text.append(" | age=").append(age);
        text.append(" | km=").append(km);
        text.append(" | fuelType=").append(fuelType);
        text.append(" | finalPrice=").append(getFinalPrice());
        text.append(" | averageKmPerYear=").append(averageKmPerYear());
        return text.toString();
    }
}