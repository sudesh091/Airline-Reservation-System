package airlinereservationsystem;
import java.util.*;
import java.io.*;

public class AirlineSystem {

    static ArrayList<Passenger> passengers = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        loadFile();

        int choice;

        do {
            System.out.println("\n==== AIRLINE RESERVATION SYSTEM ====");
            System.out.println("1. Add Passenger");
            System.out.println("2. View Passenger");
            System.out.println("3. Update Passenger");
            System.out.println("4. Delete Passenger");
            System.out.println("5. Reward Evaluation");
            System.out.println("6. Save Records");
            System.out.println("7. Exit");
            System.out.print("Enter Choice: ");

            try {
                choice = sc.nextInt();

                switch(choice) {

                    case 1:
                        addPassenger();
                        break;

                    case 2:
                        viewPassenger();
                        break;

                    case 3:
                        updatePassenger();
                        break;

                    case 4:
                        deletePassenger();
                        break;

                    case 5:
                        rewardPassenger();
                        break;

                    case 6:
                        saveFile();
                        break;

                    case 7:
                        saveFile();
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } catch(InputMismatchException e) {
                System.out.println("Enter numbers only.");
                sc.nextLine();
                choice=0;
            }

        } while(true);
    }

    static void addPassenger() {

        try {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Destination: ");
            String dest = sc.nextLine();

            Passenger p = new Passenger(id,name,email,dest);
            passengers.add(p);

            System.out.println("Passenger Added.");

        } catch(Exception e) {
            System.out.println("Error adding passenger.");
        }
    }

    static void viewPassenger() {

        System.out.print("Enter ID: ");
        int id=sc.nextInt();

        for(Passenger p: passengers){
            if(p.getId()==id){
                p.displayInfo();
                return;
            }
        }

        System.out.println("Passenger not found.");
    }

    static void updatePassenger() {

        System.out.print("Enter Passenger ID: ");
        int id=sc.nextInt();
        sc.nextLine();

        for(Passenger p: passengers){

            if(p.getId()==id){

                System.out.print("Enter New Destination: ");
                String d=sc.nextLine();

                p.updateDestination(d);

                System.out.println("Updated Successfully.");
                return;
            }
        }

        System.out.println("Passenger not found.");
    }

    static void deletePassenger() {

        System.out.print("Enter Passenger ID: ");
        int id=sc.nextInt();

        Iterator<Passenger> it=passengers.iterator();

        while(it.hasNext()) {

            Passenger p=it.next();

            if(p.getId()==id){
                it.remove();
                System.out.println("Deleted Successfully.");
                return;
            }
        }

        System.out.println("Passenger not found.");
    }

    static void rewardPassenger(){

        System.out.print("Enter Passenger ID: ");
        int id=sc.nextInt();

        for(Passenger p: passengers){

            if(p.getId()==id){
                p.addRewardPoints();
                System.out.println("50 reward points added.");
                return;
            }
        }

        System.out.println("Passenger not found.");
    }

    static void saveFile(){

        try{
            FileWriter fw=new FileWriter("passengers.txt");

            for(Passenger p: passengers){
                fw.write(p.toFileString()+"\n");
            }

            fw.close();

            System.out.println("Records saved.");

        }catch(IOException e){
            System.out.println("File saving error.");
        }
    }

    static void loadFile(){

        try{

            File file = new File("passengers.txt");

            if(!file.exists()){
                return;
            }

            Scanner fileScanner=new Scanner(file);

            while(fileScanner.hasNextLine()){

                String line=fileScanner.nextLine();

                String data[]=line.split(",");

                Passenger p=
                    new Passenger(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        data[3]
                    );

                passengers.add(p);
            }

            fileScanner.close();

        }catch(Exception e){
            System.out.println("File loading error.");
        }
    }
}
