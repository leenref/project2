public class Route {
    private String sAddress;
    private String dAddress;
    private double price;

    public Route(String startAddress, String destinationAddress, double price) {
        this.sAddress = startAddress;
        this.dAddress = destinationAddress;
        this.price = price;
    }

    public String getsAddress() {
        return sAddress;
    }

    public void setsAddress(String sAddress) {
        this.sAddress = sAddress;
    }

    public String getdAddress() {
        return dAddress;
    }

    public void setdAddress(String dAddress) {
        this.dAddress = dAddress;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
