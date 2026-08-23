/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.medicare;

/**
 *
 * @author Student
 */
public class Inpatient extends Patient {

private int wardNumber;
private String bedNumber;

public Inpatient(String patientId,
String firstName,
String lastName,
int age,
String gender,
String medicalCondition,
int wardNumber) {

super(
patientId,
firstName,
lastName,
age,
gender,
medicalCondition,
PatientCategory.INPATIENT
);

setWardNumber(wardNumber);
this.bedNumber = "Not Allocated";
}

public int getWardNumber() {
return wardNumber;
}

public final void setWardNumber(int wardNumber) {

if (wardNumber <= 0) {
throw new IllegalArgumentException(
"Ward number must be greater than zero."
);
}

this.wardNumber = wardNumber;
}

public String getBedNumber() {
return bedNumber;
}

public void setBedNumber(String bedNumber) {
this.bedNumber =
requireText(bedNumber, "Bed number");
}

@Override
public String displayDetails() {

return super.displayDetails()
+ String.format(
" | Ward: %d | Bed: %s",
wardNumber,
bedNumber
);
}
}
    

