/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.medicare;

/**
 *
 * @author Student
 */
public class Bed {
    
private final String bedNumber;
private boolean occupied;
private String patientId;

public Bed(String bedNumber) {

this.bedNumber =
Patient.requireText(bedNumber, "Bed number");

this.occupied = false;
this.patientId = null;
}

public String getBedNumber() {
return bedNumber;
}

public boolean isOccupied() {
return occupied;
}

public String getPatientId() {
return patientId;
}

public void allocateTo(String patientId) {

if (occupied) {
throw new IllegalStateException(
"Bed " + bedNumber + " is already occupied."
);
}

this.patientId =
Patient.requireText(patientId, "Patient ID");

this.occupied = true;
}

public void release() {

this.patientId = null;
this.occupied = false;
}

public String display() {

if (occupied) {
return bedNumber
+ " [OCCUPIED - "
+ patientId
+ "]";
}

return bedNumber + " [AVAILABLE]";
}
    
}
