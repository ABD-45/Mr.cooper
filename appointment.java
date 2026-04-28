import java.util.*;

public class appointment {
    String name;
    int age;
    double number;
    int medicalId;
    int bookedTime;
    boolean isBooked;
    static int[] availableSlots = {9, 10, 11, 12, 14, 15, 16, 17}; // Available time slots (hours)
    static ArrayList<Integer> bookedSlots = new ArrayList<>(); // Track globally booked slots
    
    public appointment(String name,int age,double number,int medicalId){
        this.name=name;
        this.age=age;
        this.number=number;
        this.medicalId=medicalId;
        this.bookedTime = -1;
        this.isBooked = false;
    }
    public String getName(){
        return this.name;

    }
    public double getNumber(){
        return this.number;
    }
    public void book(int time){
        if(freeSlot(time)){
            this.bookedTime = time;
            this.isBooked = true;
            bookedSlots.add(time);
            System.out.println("Appointment booked successfully at " + time + ":00");
        } else {
            System.out.println("This time slot is not available");
        }
    }
    
    public void cancel(){
        if(this.isBooked){
            bookedSlots.remove(Integer.valueOf(this.bookedTime));
            System.out.println("Appointment at " + this.bookedTime + ":00 has been cancelled successfully.");
            this.bookedTime = -1;
            this.isBooked = false;
        } else {
            System.out.println("No appointment to cancel.");
        }
    }
    public void display(){
        System.out.println("Patient Appointment Details");
        System.out.println("Name: " +this.name);
        System.out.println("Age: "+this.age);
        System.out.println("Contact Number: " + this.number);
        System.out.println("Medical ID: "+this.medicalId);
        if(this.isBooked){
            System.out.println("Booked Time: " + this.bookedTime + ":00");
        } else {
            System.out.println("Status: No appointment booked");
        }
        
    }
    public Boolean freeSlot(int slottime){
        // Check if the slot time is within available slots and not booked
        for(int slot : availableSlots){
            if(slot == slottime && !bookedSlots.contains(slottime)){
                return true;
            }
        }
        return false;
    }
    
    public static ArrayList<Integer> getAvailableSlots(){
        ArrayList<Integer> freeSlots = new ArrayList<>();
        for(int slot : availableSlots){
            if(!bookedSlots.contains(slot)){
                freeSlots.add(slot);
            }
        }
        return freeSlots;
    }

    
}
