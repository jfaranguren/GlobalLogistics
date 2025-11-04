package model;

import java.util.ArrayList;

public class Controller {

    private ArrayList<ServiceDelivery> services;

    public Controller() {
        services = new ArrayList<ServiceDelivery>();
        this.addParcelShipping("Santiago", 500, 1000, 1, 5);
        this.addExecutiveTransport("Ronaldo", 300, 2, 3, true);
    }

    public ShippingPriority calculateShippingPriority(int input) {

        return ShippingPriority.values()[input - 1];

    }

    public VehicleType calculateVehiculeType(int input) {

        return VehicleType.values()[input - 1];

    }

    public String getCodeSeries() {
        int code = 0;
        if (!services.isEmpty()) {
            code = services.size();
        }
        return "S-" + (code + 1);
    }

    // Pending
    public boolean addParcelShipping(String clientName, double baseCost, double distance,
            int shippingPriority, double weight) {

        ShippingPriority priority = calculateShippingPriority(shippingPriority);

        return false;

    }

    // Pending
    public boolean addExecutiveTransport(String clientName, double distance, int vehicleType,
            int numberOfPassengers, boolean vipService) {

        VehicleType type = calculateVehiculeType(vehicleType);

        return false;

    }

    // Pending
    public String getInfoServicesShipping() {

        String info = null;

        return info;
    }

    // Pending
    public String getInfoServicesExecutive() {

        String info = null;

        return info;
    }

    // Pending
    public String getInfoCostsGeneralServices() {
        String info = null;

        return info;
    }

    // Pending
    public String getBenefitsAllServices() {
        String info = null;

        return info;
    }
}
