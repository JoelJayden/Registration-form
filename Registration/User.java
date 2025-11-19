package src;

import java.time.LocalDate;

public class User {
    private int id;
    private String name;
    private String mobile;
    private String gender;
    private LocalDate dob;
    private String address;
    private boolean termsAccepted;
    
    public User() {}
    
    public User(String name, String mobile, String gender, LocalDate dob, String address, boolean termsAccepted) {
        this.name = name;
        this.mobile = mobile;
        this.gender = gender;
        this.dob = dob;
        this.address = address;
        this.termsAccepted = termsAccepted;
    }
    
    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }
    
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    
    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public boolean isTermsAccepted() { return termsAccepted; }
    public void setTermsAccepted(boolean termsAccepted) { this.termsAccepted = termsAccepted; }
    
    @Override
    public String toString() {
        return String.format("ID: %d, Name: %s, Gender: %s, Mobile: %s, DOB: %s", 
            id, name, gender, mobile, dob.toString());
    }
}