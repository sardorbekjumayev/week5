public class SmartDevice {

    private String brand;
    private boolean isPowerOn;

    public SmartDevice(String brand, boolean isPowerOn){
        this.brand = brand;
        this.isPowerOn = isPowerOn;
    }

    @Override
    public String toString(){
        return "Brand: " + brand + ", Power: " + (isPowerOn ? "ON" : "OFF");
    }

}
