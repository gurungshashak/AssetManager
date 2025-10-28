package com.pluralsight;

public class House extends Asset {
    protected String address;
    protected int condition;
    protected int squareFoot;
    protected int lotSize;


    public House(String description, String dataAcquired, double originalCost, String address, int condition, int squareFoot, int lotSize) {
        super("House","5 Rooms and 2.5 Bathroom",50000);
        this.address = address;
        this.condition = condition;
        this.squareFoot = squareFoot;
        this.lotSize = lotSize;
    }


    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public int getCondition() {
        return condition;
    }
    public void setCondition(int condition) {
        this.condition = condition;
    }
    public int getSquareFoot() {
        return squareFoot;
    }
    public int getLotSize() {
        return lotSize;
    }
    public void setSquareFoot(int squareFoot) {
        this.squareFoot = squareFoot;
    }

    @Override
    public double getValue(){
        if(this.condition == 1){
            double value = (180 * this.squareFoot) + (.25 * this.lotSize);
            return value;
        }else if(this.condition == 2){
            double value = (130 * this.squareFoot) + (.25 * this.lotSize);
            return value;
        }else if(this.condition == 3){
            double value = (90 * this.squareFoot) + (.25 * this.lotSize);
            return value;
        }else if(this.condition == 4){
            double value = (80 * this.squareFoot) + (.25 * this.lotSize);
            return value;
        }
        return 0;
    }
}
