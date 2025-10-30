package com.pluralsight;
//when creating the cash it doses not let you make a class just with extends Asset
//the options it gives me to address this issues is to
//Implement a method that override the getValue Method and return 0
//getValue method is not implemented


public class Cash extends Asset{
    public Cash(String description, String dateAcquired, double originalCost) {
        super(description, dateAcquired, originalCost);
    }


    @Override
    public double getValue(){
        return getAllValues();
        //will just return the stored value
    }

}
