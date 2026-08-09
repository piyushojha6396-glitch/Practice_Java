public class Customer {
    String customerName;
    String carNumber;
    String carType;

    public Customer(String customerName, String carNumber, String carType) {
        this.customerName = customerName;
        this.carNumber = carNumber;
        this.carType = carType;
    }


    public String getCustomerName() {
        return customerName;
    }

    public String getCarNumber() {
        return carNumber;
    }

    public String getCarType() {
        return carType;
    }

    public void setCarNumber(String carNumber) {
        this.carNumber = carNumber;
    }

    public void setCarType(String carType) {
        this.carType = carType;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
}
