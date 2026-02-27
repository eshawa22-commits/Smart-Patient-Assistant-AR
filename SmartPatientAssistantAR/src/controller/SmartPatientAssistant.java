/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import model.Patient; // Import the class from the model package [7]

public class SmartPatientAssistant {

    public static void main(String[] args) {
        // Create a new Patient object with sample data
        Patient p1 = new Patient(1001, "Ahmad Ali", "ahmad@mail.com");

        // Execute functions and print results to the Output console
        System.out.println("--- Patient System Simulation ---");
        p1.login(); 
        System.out.println(p1.getProfile());
        
        System.out.println("\nBUILD SUCCESSFUL");
    }
}
   

