package com.pluralsight;

import java.util.Scanner;

public class ScreenData {
    House newHouse = new House("House","4 Rooms and 2 Bathroom",70000,"Rochester NY",1,150,50);
    Vehicle newVehicle = new Vehicle("Car","Engine 1.8L and 4 Sits",10000,"Honda",11,115000);
    private void homePage(){
        System.out.println("====What Asset Would you like to See===");
        System.out.println("=======================================");
        System.out.println();
        System.out.println("\t1) House ");
        System.out.println("\t2) Vehicle ");
        System.out.println("\t0) Exit ");
    }

    public void Run(){
       while (true) {
           Scanner input = new Scanner(System.in);
           homePage();
           System.out.print("\nSelect a Asset Type: ");
           String type = input.nextLine();

           switch (type) {
               case "1":
                   houseDisplay();
                   System.out.println("\n\tPress Enter To Continue");
                   input.nextLine();
                   break;
               case "2":
                   vehicleDisplay();
                   System.out.println("\n\tPress Enter To Continue");
                   input.nextLine();
                   break;
               case "0":
                   System.exit(0);
               default:
                   System.out.println("\tInvalid Input");

           }
       }
    }

    private void houseDisplay(){
        System.out.println("\t\t" + newHouse.getDescription());
        System.out.println("It Has: " + newHouse.getDateAcquired());
        System.out.println("Address: " + newHouse.getAddress());
        System.out.println("Price: " + newHouse.getValue());
    }

    private void vehicleDisplay(){
        System.out.println("\t\t" + newVehicle.getDescription());
        System.out.println("Model: " + newVehicle.getMakeModel());
        System.out.println("It Has: " + newVehicle.getDateAcquired());
        System.out.println("price: " + newVehicle.getValue());
    }

}
