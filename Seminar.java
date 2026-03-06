/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg2023assm;

/**
 *
 * @author Admin
 */
public class Seminar {
    private int category;
    private String title;
    private String date;
    private String time;
    private String vendorId;
    private int availableSeats;

    public Seminar(int category, String title, String date, String time, String vendorId) {
        this.category = category;
        this.title = title;
        this.date = date;
        this.time = time;
        this.vendorId=vendorId;
        this.availableSeats = 50;
    }

    public int getCategory() {
        return category;
    }

    public void setCategory(int category) {
        this.category = category;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getVendorId() {
        return vendorId;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
    
}
