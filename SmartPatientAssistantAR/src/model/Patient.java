
package model;

public class Patient {
      // Applying Information Hiding using private attributes [1, 2]
    private int patientID;
    private String name;
    private String email;

    // Constructor to initialize patient data [3, 4]
    public Patient(int id, String name, String email) {
        this.patientID = id;
        this.name = name;
        this.email = email;
    }

    // Public method to simulate login process [5, 6]
    public void login() {
        System.out.println("Login Successful for patient: " + name);
    }

    // Public method to retrieve profile information [5, 6]
    public String getProfile() {
        return "Patient ID: " + patientID + " | Name: " + name + " | Email: " + email;
    }  
}
