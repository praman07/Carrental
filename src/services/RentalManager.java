package services;

import models.Car;
import models.Customer;
import models.Rental;

import java.util.ArrayList;
import java.util.List;

public class RentalManager {
    private List<Car> cars;
    private List<Customer> customers;
    private List<Rental> rentals;

    public RentalManager() {
        cars = new ArrayList<>();
        customers = new ArrayList<>();
        rentals = new ArrayList<>();
        
        // Load initial dummy data
        loadDummyData();
    }

    private void loadDummyData() {
        addCar(new Car("C001", "Volkswagen", "T-Roc", 2022, 58.74, "src/resources/images/vw_troc.png", "Automatic", 5, "SUV"));
        addCar(new Car("C002", "BMW", "M440i", 2023, 159.99, "src/resources/images/bmw_m440.png", "Automatic", 4, "Coupe"));
        addCar(new Car("C003", "Mercedes", "AMG GT 63 S", 2024, 250.00, "src/resources/images/mercedes_amg.png", "Automatic", 4, "Coupe"));
        addCar(new Car("C004", "Hyundai", "Santro", 2021, 35.00, "src/resources/images/hyundai_santro.png", "Manual", 4, "Hatchback"));
    }

    public void addCar(Car car) { cars.add(car); }
    public void addCustomer(Customer customer) { customers.add(customer); }
    public void addRental(Rental rental) { rentals.add(rental); }

    public List<Car> getAvailableCars() {
        List<Car> availableCars = new ArrayList<>();
        for (Car car : cars) {
            if (car.isAvailable()) {
                availableCars.add(car);
            }
        }
        return availableCars;
    }

    public List<Car> getRentedCars() {
        List<Car> rentedCars = new ArrayList<>();
        for (Car car : cars) {
            if (!car.isAvailable()) {
                rentedCars.add(car);
            }
        }
        return rentedCars;
    }
    
    public List<Car> getAllCars() {
        return cars;
    }

    public Car getCarById(String id) {
        for (Car car : cars) {
            if (car.getId().equalsIgnoreCase(id)) {
                return car;
            }
        }
        return null; // Car not found
    }

    public boolean rentCar(Car car, Customer customer, int days) {
        if (car.isAvailable()) {
            car.setAvailable(false);
            if(!customers.contains(customer)){
                addCustomer(customer);
            }
            Rental rental = new Rental(car, customer, days);
            addRental(rental);
            return true;
        }
        return false;
    }

    public String returnCar(String carId, String licenseNumber, int actualDays) {
        Car carToReturn = getCarById(carId);
        if (carToReturn == null || carToReturn.isAvailable()) {
            return null; // Invalid return
        }
        
        // Find active rental matching both Car ID and Customer License
        Rental activeRental = null;
        for (Rental rental : rentals) {
            if (rental.getCar().getId().equalsIgnoreCase(carId) && 
                rental.getCustomer().getDrivingLicense().equalsIgnoreCase(licenseNumber)) {
                activeRental = rental;
                break;
            }
        }
        
        if (activeRental != null) {
            carToReturn.setAvailable(true);
            return activeRental.generateInvoice(actualDays);
        }
        
        return null; // Returns null if license doesn't match or rental not found
    }
}
