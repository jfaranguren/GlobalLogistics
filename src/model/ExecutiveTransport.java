package model;

public class ExecutiveTransport extends ServiceDelivery {

    private VehicleType vehicleType;
    private int numberOfPassengers;
    private boolean vipService;

    public ExecutiveTransport(VehicleType vehicleType, int numberOfPassengers, String codeService,
            String clientName, double distance, boolean vipService) {
        super(codeService, clientName, 0, distance);
        this.vehicleType = vehicleType;
        this.numberOfPassengers = numberOfPassengers;
        this.vipService = vipService;

    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public int getNumberOfPassengers() {
        return numberOfPassengers;
    }

    public void setNumberOfPassengers(int numberOfPassengers) {
        this.numberOfPassengers = numberOfPassengers;
    }

}
