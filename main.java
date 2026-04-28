import java.util.*;
public  class main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ArrayList<appointment> app=new ArrayList<>();

        Boolean exit=true;
        while(exit){
            System.out.println("Hospital Appointment Booking System");
            System.out.println("1. View booked appointments");
            System.out.println("2. Register as new Patient");
            System.out.println("3. Book an appointment");
            System.out.println("4. Cancel appointment");
            System.out.println("5. Exit");
            

            int choice =sc.nextInt();
            switch(choice){
                case 1:
                    if(app.isEmpty()){
                        System.out.println("No appointments booked yet.\n");
                    } else {
                        for(appointment bookings:app){
                            bookings.display();
                        }
                    }
                    break;
                case 2:
                    System.out.println("Enter your name:");
                    String name=sc.next();
                    System.out.println("Enter your age:");
                    int age=sc.nextInt();
                    System.out.println("Enter your contact number:");//user already found test case have to be done.
                    double number=sc.nextDouble();
                    System.out.println("Enter your medicalId:");
                    int medicalId=sc.nextInt();
                    app.add(new appointment(name,age,number,medicalId));
                    System.out.println("Patient added successfully.");
                    break;
                case 3:
                        System.out.println("Enter your name");
                        String tempName=sc.next();
                        System.out.println("Enter your contact number:");
                        double tempNumber=sc.nextDouble();
                        Boolean found=false;
                        for(appointment patient:app){
                            if(patient.getName().equals(tempName) && patient.getNumber()==tempNumber){
                                found=true;
                                System.out.print("Enter the doctorId: ");
                                String tempdoc=sc.next();
                                System.out.println("\nAvailable slots are:");
                                ArrayList<Integer> availableSlots = appointment.getAvailableSlots();
                                if(availableSlots.isEmpty()){
                                    System.out.println("No available slots at this time.");
                                } else {
                                    for(Integer slot : availableSlots){
                                        System.out.print(slot + ":00 ");
                                    }
                                    System.out.println();
                                }
                                System.out.println("Enter timing:");
                                int slottime=sc.nextInt();
                                patient.book(slottime);
                            }
                        }
                        if(!found){
                            System.out.println("Patient not found please register.");
                        }
                        break;
                    
                case 4:
                    System.out.println("Enter your name:");
                    String cancelName=sc.next();
                    System.out.println("Enter your contact number:");
                    double cancelNumber=sc.nextDouble();
                    Boolean foundForCancel=false;
                    for(appointment patient:app){
                        if(patient.getName().equals(cancelName) && patient.getNumber()==cancelNumber){
                            foundForCancel=true;
                            patient.cancel();
                            System.out.println("\nAvailable slots now:");
                            ArrayList<Integer> updatedSlots = appointment.getAvailableSlots();
                            for(Integer slot : updatedSlots){
                                System.out.print(slot + ":00 ");
                            }
                            System.out.println();
                        }
                    }
                    if(!foundForCancel){
                        System.out.println("Patient not found.");
                    }
                    break;
                case 5:
                    exit=false;
                    break;


            }

        }
    }
    
}
