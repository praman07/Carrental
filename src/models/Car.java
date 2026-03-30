package models;

public class Car {
    private String id;
    private String make;
    private String model;
    private int year;
    private double basePricePerDay;
    private boolean isAvailable;
    
    // New fields for UI overhaul
    private String imagePath;
    private String transmission;
    private int seats;
    private String carType;

    public Car(String id, String make, String model, int year, double basePricePerDay, 
               String imagePath, String transmission, int seats, String carType) {
        this.id = id;
        this.make = make;
        this.model = model;
        this.year = year;
        this.basePricePerDay = basePricePerDay;
        this.isAvailable = true; // All cars are available by default
        this.imagePath = imagePath;
        this.transmission = transmission;
        this.seats = seats;
        this.carType = carType;
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getMake() { return make; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public double getBasePricePerDay() { return basePricePerDay; }
    
    public String getImagePath() { return imagePath; }
    public String getTransmission() { return transmission; }
    public int getSeats() { return seats; }
    public String getCarType() { return carType; }
    
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    // Calculate rental price based on number of days
    public double calculateRentalPrice(int rentalDays) {
        return basePricePerDay * rentalDays;
    }

    @Override
    public String toString() {
        return make + " " + model + " (" + year + ")";
    }
}
