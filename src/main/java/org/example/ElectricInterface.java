package org.example;

/**
 * Defines operations specific to electric vehicles in the dealership.
 */
public interface ElectricInterface {

    /**
     * Checks whether this electric vehicle falls into the same range category
     * as another vehicle (within 5 kWh battery capacity difference).
     *
     * @param other the vehicle to compare against
     * @return {@code true} if both are electric vehicles with similar battery capacity; {@code false} otherwise
     */
    boolean hasSameRangeCategory(Vehicle other);

    /**
     * Calculates the estimated battery cost share based on battery capacity.
     *
     * @return the battery cost share value
     */
    int batteryCostShare();
}