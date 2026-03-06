/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg2023assm;

/**
 *
 * @author Admin
 */
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class VendorRegistration {
    private List<Vendor> vendors;
    private static final String VENDOR_DATA_FILE = "vendors.txt";

    public VendorRegistration() {
        vendors = new ArrayList<>();
        loadVendorData();
    }

    // Register a new vendor and return true if registration is successful
    public boolean registerVendor(String vendorName, String email, String vendorId, String password) {
        // Check if the vendorId already registered
        for (Vendor existingVendor : vendors) {
            if (existingVendor.getVendorId().equals(vendorId)) {
                return false;  // Vendor already registered, registration failed
            }
        }

        Vendor newVendor = new Vendor(vendorName, email, vendorId, password);
        vendors.add(newVendor);
        saveVendorData();
        return true; // Registration successful
    }

    // Authenticate vendor based on vendorId and password
    public boolean authenticateVendor(String vendorId, String password) {
        for (Vendor vendor : vendors) {
            if (vendor.getVendorId().equals(vendorId) && vendor.getPassword().equals(password)) {
                return true; // Vendor is authenticated
            }
        }
        return false; // Vendor not found or password doesn't match
    }

    // Save vendor data to a file
    private void saveVendorData() {
        try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(VENDOR_DATA_FILE))) {
            outputStream.writeObject(vendors);
        } catch (IOException e) {
        }
    }

    // Load vendor data from a file
    private void loadVendorData() {
        try (ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(VENDOR_DATA_FILE))) {
            vendors = (List<Vendor>) inputStream.readObject();
        } catch (IOException | ClassNotFoundException e) {
        }
    }

    // Find the vendor password by vendorId
    public Vendor findVendorById(String email,String vendorId) {
        for (Vendor vendor : vendors) {
           if (vendor.getVendorId().equals(vendorId) && vendor.getEmail().equals(email)) {
            return vendor; // Return the user object that matches both email and userId
            }
        }
        return null; // Vendor not found
    }
}
