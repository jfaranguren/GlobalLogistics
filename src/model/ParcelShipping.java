package model;

public class ParcelShipping extends ServiceDelivery {

    private ShippingPriority shippingPriority;
    private double weight;

    public ParcelShipping(ShippingPriority shippingPriority, double weight, double baseCost, String codeService,
            String clientName, double distance) {
        super(codeService, clientName, baseCost, distance);
        this.shippingPriority = shippingPriority;
        this.weight = weight;
    }

    public ShippingPriority getShippingPriority() {
        return shippingPriority;
    }

    public void setShippingPriority(ShippingPriority shippingPriority) {
        this.shippingPriority = shippingPriority;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

}