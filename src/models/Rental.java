package models;

import java.util.Date;
import java.util.UUID;

public class Rental {
    private String rentalId;
    private Car car;
    private Customer customer;
    private int days;
    private double totalPrice;
    private Date rentDate;

    public Rental(Car car, Customer customer, int days) {
        this.rentalId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.car = car;
        this.customer = customer;
        this.days = days;
        this.rentDate = new Date();
        this.totalPrice = car.calculateRentalPrice(days);
    }

    public String getRentalId() { return rentalId; }
    public Car getCar() { return car; }
    public Customer getCustomer() { return customer; }
    public int getDays() { return days; }
    public double getTotalPrice() { return totalPrice; }
    public Date getRentDate() { return rentDate; }
    
    public String generateInvoice(int actualDaysKept) {
        double baseCost = car.calculateRentalPrice(days);
        double finalCost = baseCost;
        double lateFee = 0;
        
        StringBuilder invoice = new StringBuilder();
        invoice.append("-------------- LUXURY FLEET INVOICE --------------\n");
        invoice.append("Rental ID: ").append(rentalId).append("\n");
        invoice.append("Customer: ").append(customer.getName()).append(" (").append(customer.getPhone()).append(")\n");
        invoice.append("Vehicle: ").append(car.getMake()).append(" ").append(car.getModel()).append("\n");
        invoice.append("Intended Days: ").append(days).append("\n");
        invoice.append("Actual Days Kept: ").append(actualDaysKept).append("\n");
        invoice.append("Base Cost: $").append(String.format("%.2f", baseCost)).append("\n");
        
        if (actualDaysKept > days) {
            int extraDays = actualDaysKept - days;
            // 50% penalty on base daily rate for every late day
            double penaltyRate = car.getBasePricePerDay() * 1.5;
            lateFee = extraDays * penaltyRate;
            finalCost += lateFee;
            invoice.append("Late Fee Applied (").append(extraDays).append(" extra days): $").append(String.format("%.2f", lateFee)).append("\n");
        } else if (actualDaysKept < days) {
            invoice.append("Early Return: (No refund policy for early check-in)\n");
        }
        
        invoice.append("--------------------------------------------------\n");
        invoice.append("TOTAL PAYMENT DUE: $").append(String.format("%.2f", finalCost)).append("\n");
        
        this.totalPrice = finalCost; // Update final recorded price
        return invoice.toString();
    }
}
