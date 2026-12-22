package com.devyani.controller;

public class userdata {
    String name;

    String date;
    String clientDetails;
    int dueAmount;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDate() {
        return date;
    }
    public void setDate(String date) {
        this.date = date;
    }
    public String getClientDetails() {
        return clientDetails;
    }
    public void setClientDetails(String clientDetails) {
        this.clientDetails = clientDetails;
    }
    public int getDueAmount() {
        return dueAmount;
    }
    public void setDueAmount(int dueAmount) {
        this.dueAmount = dueAmount;
    }
    public int getInvoiceAMount() {
        return invoiceAMount;
    }
    public void setInvoiceAMount(int invoiceAMount) {
        this.invoiceAMount = invoiceAMount;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    int invoiceAMount;
    String status;
 
}
