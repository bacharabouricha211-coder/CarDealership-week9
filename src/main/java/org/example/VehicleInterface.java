package org.example;

/**
 * Defines the core operations supported by any vehicle in the dealership.
 */
public interface VehicleInterface {

    /**
     * Applies a percentage discount to the vehicle's base price.
     *
     * @param percentage the discount percentage (between 0 and 100)
     */
    void applyDiscount(int percentage);

    /**
     * Calculates and returns the final selling price of the vehicle.
     *
     * @return the final price rounded to the nearest integer
     */
    int getFinalPrice();

    /**
     * Calculates the average kilometers driven per year.
     *
     * @return average annual mileage in kilometers
     */
    double averageKmPerYear();

    /**
     * Returns a formatted string representation of the vehicle.
     *
     * @return string describing the vehicle's attributes
     */
    String toString();
}