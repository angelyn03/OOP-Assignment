/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg2023assm;

/**
 *
 * @author Admin
 */
public class Vendor extends Person {
    private String vendorId;
    private String password;

    public Vendor(String name, String email, String vendorId, String password) {
        super(name, email);
        this.vendorId = vendorId;
        this.password = password;
    }

    public String getVendorId() {
        return vendorId;
    }

    public void setVendorId(String vendorId) {
        this.vendorId = vendorId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


}
