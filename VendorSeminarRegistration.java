/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg2023assm;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class VendorSeminarRegistration {
    private List<Seminar> seminars;
    
    private static final String SEMINAR_REGISTER_FILE = "seminar.txt";
    
    
    public VendorSeminarRegistration() {
        seminars = new ArrayList<>();
        loadSeminars();
    }

    public void saveSeminarInfo(int category, String title,String  date,String time,String vendorId) {
        Seminar seminar = new Seminar(category, title, date, time, vendorId);
        seminars.add(seminar);

        saveSeminars();
    }

    private void saveSeminars() {
        try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(SEMINAR_REGISTER_FILE))) {
            outputStream.writeObject(seminars);
        } catch (IOException e) {
        }
    }

    private void loadSeminars() {
        try (ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(SEMINAR_REGISTER_FILE))) {
            seminars = (List<Seminar>) inputStream.readObject();
        } catch (IOException | ClassNotFoundException e) {
     
        }
    }
public double getSeminarFee(int category) {
    switch (category) {
        case 1:
            return 30.00;
        case 2:
            return 25.00;
        case 3:
            return 32.00;
        default:
            return 0.00; // Default to 0 for unknown categories
    }
}
    public String getCategoryName(int category) {
        switch (category) {
            case 1:
                return "Health&Wellness"  ;
            case 2:
                return "Leadership";
            case 3:
                return "Personal Development";
            default:
                return "Others";
        }
    }
    
    public List<Seminar> getAllSeminars() {
        //System.out.println("Number of seminars: " + seminars.size());
        return seminars;
}

//    @Override
//    public String toString(){
//    return "Registered Seminars By Vendor:"+vendorId +"\nCategory :"+getCategoryName(seminar.getCategory())+
//            "Title: " + seminar.getTitle() +"Date: " + seminar.getDate()+"Time: " + seminar.getTime()+"---------------------------";
//    }
    
public String toString(String vendorId) {
 String result = null;

    for (Seminar seminar : seminars) {
        if (seminar.getVendorId().equals(vendorId)) {
           result=   "Registered Seminars By Vendor:" + vendorId + "\nCategory: " 
                    + getCategoryName(seminar.getCategory()) + "\nTitle: " 
                    + seminar.getTitle() + "\nDate: " 
                    + seminar.getDate() + "\nTime: " + seminar.getTime() 
                   + "\nFees:RM"+getSeminarFee(seminar.getCategory())+
                   "\n---------------------------";
        }}
        return result;}



}
