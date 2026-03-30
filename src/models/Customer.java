package models;

public class Customer {
    private String id;
    private String name;
    private String phone;
    private String drivingLicense;

    public Customer(String id, String name, String phone, String drivingLicense) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.drivingLicense = drivingLicense;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getDrivingLicense() { return drivingLicense; }
    
    @Override
    public String toString() {
        return name + " (" + phone + ")";
    }
}
