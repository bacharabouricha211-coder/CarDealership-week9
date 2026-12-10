package org.example;

/**
 * Represents an electric vehicle with battery capacity and optional heat pump features.
 */
public class ElectricVehicle extends Vehicle implements ElectricInterface {
    private int batteryCapacity;
    private boolean hasHeatPump;

    /**
     * Constructs a new {@code ElectricVehicle}.
     *
     * @param brand           the manufacturer brand
     * @param model           the vehicle model name
     * @param basePrice       the initial base price
     * @param age             the age of the vehicle in years
     * @param km              the total mileage in kilometers
     * @param batteryCapacity the battery capacity in kWh
     * @param hasHeatPump     whether the vehicle is equipped with a heat pump
     */
    public ElectricVehicle(String brand, String model, double basePrice,
                           int age, double km, int batteryCapacity,
                           boolean hasHeatPump) {
        super(brand, model, basePrice, age, km, FuelType.HYBRID);
        Dealership.LOGGER.info("Creating ElectricVehicle: " + brand + " " + model
                + " (batteryCapacity=" + batteryCapacity + ", hasHeatPump=" + hasHeatPump + ")");
        this.batteryCapacity = batteryCapacity;
        this.hasHeatPump = hasHeatPump;
    }

    /**
     * Returns the battery capacity in kWh.
     *
     * @return the battery capacity
     */
    public int getBatteryCapacity() {
        Dealership.LOGGER.info("getBatteryCapacity() called");
        return batteryCapacity;
    }

    /**
     * Sets the battery capacity in kWh.
     *
     * @param batteryCapacity the new battery capacity
     */
    public void setBatteryCapacity(int batteryCapacity) {
        Dealership.LOGGER.info("setBatteryCapacity() called with batteryCapacity=" + batteryCapacity);
        this.batteryCapacity = batteryCapacity;
    }

    /**
     * Returns whether this electric vehicle has a heat pump.
     *
     * @return {@code true} if equipped with a heat pump; {@code false} otherwise
     */
    public boolean hasHeatPump() {
        Dealership.LOGGER.info("hasHeatPump() called");
        return hasHeatPump;
    }

    /**
     * Sets whether this electric vehicle has a heat pump.
     *
     * @param hasHeatPump {@code true} if equipped with a heat pump
     */
    public void setHasHeatPump(boolean hasHeatPump) {
        Dealership.LOGGER.info("setHasHeatPump() called with hasHeatPump=" + hasHeatPump);
        this.hasHeatPump = hasHeatPump;
    }

    /**
     * Calculates the final price including electric vehicle surcharges for
     * high battery capacity and heat pump equipment.
     *
     * @return the final selling price rounded to the nearest integer
     */
    @Override
    public int getFinalPrice() {
        Dealership.LOGGER.info("ElectricVehicle.getFinalPrice() called");
        double multiplier = 1.0;
        if (batteryCapacity >= 60) multiplier += 0.10;
        if (hasHeatPump) multiplier += 0.05;
        return (int) Math.round(super.getFinalPrice() * multiplier);
    }

    /**
     * Returns a formatted string representation including battery capacity and heat pump info.
     *
     * @return string describing the electric vehicle
     */
    @Override
    public String toString() {
        Dealership.LOGGER.info("ElectricVehicle.toString() called");
        return super.toString() + " | batteryCapacity=" + batteryCapacity
                + " | hasHeatPump=" + hasHeatPump;
    }

    /**
     * Checks whether another vehicle is an electric vehicle within 5 kWh of this vehicle's battery capacity.
     *
     * @param other the vehicle to compare against
     * @return {@code true} if in the same range category; {@code false} otherwise
     */
    @Override
    public boolean hasSameRangeCategory(Vehicle other) {
        Dealership.LOGGER.info("hasSameRangeCategory() called");
        if (!(other instanceof ElectricVehicle)) return false;
        ElectricVehicle electric = (ElectricVehicle) other;
        return Math.abs(batteryCapacity - electric.batteryCapacity) <= 5;
    }

    /**
     * Calculates the estimated cost share of the battery.
     *
     * @return the battery cost share
     */
    @Override
    public int batteryCostShare() {
        Dealership.LOGGER.info("batteryCostShare() called");
        return batteryCapacity * 25_000;
    }
}