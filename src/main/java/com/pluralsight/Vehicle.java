package com.pluralsight;

public class Vehicle extends Asset {
    protected String makeModel;
    protected int year;
    protected int odometer;

    public Vehicle(String description, String dataAcquired, double originalCost, String makeModel, int year, int odometer) {
        super("Car","Engine 5.0L and 5 Sits",10000);
        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }



    public String getMakeModel() {
        return makeModel;
    }
    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }
    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }
    public int getOdometer() {
        return odometer;
    }
    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }

   @Override
    public double getValue(){
        int currentYear = 2025;
        int carAge = currentYear-year;
        double cost = this.originalCost;
        //0 - 3 years
       // 4 - 6 years
       // 7 - 10 years
       // 10 years minus 1,000
       if(year >= 0 || year <=3){
           cost = this.originalCost - (this.originalCost * .03);
       }else if(year >= 4 || year <=6){
           cost = this.originalCost - (this.originalCost * .06);
       }else if(year >= 7 || year <=9){
           cost = this.originalCost - (this.originalCost * .08);
       }else if(year == 10){
           cost = 1000;
       }


        boolean reduce = makeModel.contains("Honda") || makeModel.contains("Toyota");
        if (odometer > 100000 && !reduce ){
            cost = .75*this.originalCost;
        }
        return cost;
    }
}
