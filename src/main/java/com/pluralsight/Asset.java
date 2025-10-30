package com.pluralsight;

public abstract class Asset {
    protected String description;
    protected String dateAcquired;
    protected double originalCost;

    public Asset(String description, String dateAcquired, double originalCost) {
        this.description = description;
        this.dateAcquired = dateAcquired;
        this.originalCost = originalCost;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getDateAcquired() {
        return dateAcquired;
    }
    public void setDateAcquired(String dateAcquired) {
        this.dateAcquired = dateAcquired;
    }

    public double getOriginalCost() {
        return originalCost;
    }
    public void setOriginalCost(double originalCost) {
        this.originalCost = originalCost;
    }

    // abstract method now
    public abstract double getValue();
    // only worked when body of the method is removed

    //when adding the abstract to the getvalue Method it doses not like it
    //aslo tells me that it found two other classes it found the same Method at

    //another way to move the getValue method to the subclass
    protected double getAllValues(){
        return getValue();
    }
    //make a method to return the getValue it allows the subclass to access
}

