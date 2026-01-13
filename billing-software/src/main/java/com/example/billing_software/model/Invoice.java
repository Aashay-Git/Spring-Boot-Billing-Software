package com.example.billing_software.model;

import java.util.UUID;

public class Invoice {
    private final String invoiceId;
    private String invoiceDate;
    private Customer customer;
    private double totalAmount;
    private double totalTax;
    private float discount;
    private double finalAmount;

    public Invoice(String invoiceDate, Customer customer, double totalAmount, double totalTax, float discount, double finalAmount) {
        this.invoiceId = UUID.randomUUID().toString();
        this.invoiceDate = invoiceDate;
        this.customer = customer;
        this.totalAmount = totalAmount;
        this.totalTax = totalTax;
        this.discount = discount;
        this.finalAmount = finalAmount;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

//    public void setInvoiceId(String invoiceId) {
//        this.invoiceId = invoiceId;
//    }

    public String getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(String invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public double getTotalTax() {
        return totalTax;
    }

    public void setTotalTax(double totalTax) {
        this.totalTax = totalTax;
    }

    public float getDiscount() {
        return discount;
    }

    public void setDiscount(float discount) {
        this.discount = discount;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public void setFinalAmount(double finalAmount) {
        this.finalAmount = finalAmount;
    }

    @Override
    public String toString() {
        return "Invoice{" +
                "invoiceId='" + invoiceId + '\'' +
                ", invoiceDate='" + invoiceDate + '\'' +
                ", customer=" + customer +
                ", totalAmount=" + totalAmount +
                ", totalTax=" + totalTax +
                ", discount=" + discount +
                ", finalAmount=" + finalAmount +
                '}';
    }
}
