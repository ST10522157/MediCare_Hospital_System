/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.medicare;

/**
 *
 * @author Student
 */
public class Patient {
    



private String patientId;
private String firstName;
private String lastName;
private int age;
private String gender;
private String medicalCondition;
private PatientCategory category;

public Patient(String patientId, String firstName, String lastName,
int age, String gender, String medicalCondition,
PatientCategory category) {

setPatientId(patientId);
setFirstName(firstName);
setLastName(lastName);
setAge(age);
setGender(gender);
setMedicalCondition(medicalCondition);

if (category == null) {
throw new IllegalArgumentException(
"Patient category is required."
);
}

this.category = category;
}

public String getPatientId() {
return patientId;
}

public final void setPatientId(String patientId) {
this.patientId = requireText(patientId, "Patient ID");
}

public String getFirstName() {
return firstName;
}

public final void setFirstName(String firstName) {
this.firstName = requireText(firstName, "First name");
}

public String getLastName() {
return lastName;
}

public final void setLastName(String lastName) {
this.lastName = requireText(lastName, "Last name");
}

public int getAge() {
return age;
}

public final void setAge(int age) {
if (age < 0 || age > 120) {
throw new IllegalArgumentException(
"Age must be between 0 and 120."
);
}

this.age = age;
}

public String getGender() {
return gender;
}

public final void setGender(String gender) {
this.gender = requireText(gender, "Gender");
}

public String getMedicalCondition() {
return medicalCondition;
}

public final void setMedicalCondition(String medicalCondition) {
this.medicalCondition =
requireText(medicalCondition, "Medical condition");
}

public PatientCategory getCategory() {
return category;
}

public void setCategory(PatientCategory category) {
if (category == null) {
throw new IllegalArgumentException(
"Patient category is required."
);
}

this.category = category;
}

public String displayDetails() {
return String.format(
"ID: %s | Name: %s %s | Age: %d | Gender: %s | Condition: %s | Category: %s",
patientId,
firstName,
lastName,
age,
gender,
medicalCondition,
category
);
}

protected static String requireText(
String value,
String fieldName) {

if (value == null || value.trim().isEmpty()) {
throw new IllegalArgumentException(
fieldName + " cannot be empty."
);
}

return value.trim();
}

@Override
public String toString() {
return displayDetails();
}
    
    
}
