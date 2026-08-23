/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.medicare;


/**
 *
 * @author Student
 */
public class Main {

private final Scanner scanner = new Scanner(System.in);
private final PatientManager manager = new PatientManager();

public static void main(String[] args) {
new Main().run();
}

private void run() {

System.out.println("===============================================");
System.out.println("   MEDICARE HOSPITAL PATIENT ADMISSION SYSTEM");
System.out.println("===============================================");

boolean running = true;

while (running) {

printMenu();

int choice = readInt("Select an option: ");

try {

switch (choice) {

case 1:
registerPatient();
break;

case 2:
searchPatient();
break;

case 3:
updatePatient();
break;

case 4:
deletePatient();
break;

case 5:
allocateBed();
break;

case 6:
releaseBed();
break;

case 7:
System.out.print(
manager.displayWardLayout()
);
break;

case 8:
displayBeds(true);
break;

case 9:
displayBeds(false);
break;

case 10:
System.out.print(
manager.generatePatientReport()
);
break;

case 11:
System.out.print(
manager.generateBedOccupancyReport()
);
break;

case 12:
displaySortedPatients();
break;

case 13:
displaySummary();
break;

case 0:
running = false;

System.out.println(
"Thank you for using MediCare Hospital System."
);
break;

default:
System.out.println(
"Invalid option."
);
}

} catch (
IllegalArgumentException
| IllegalStateException ex) {

System.out.println(
"ERROR: " + ex.getMessage()
);
}
}

scanner.close();
}

private void printMenu() {

System.out.println("\n---------------- MAIN MENU ----------------");

System.out.println("1. Register new patient");
System.out.println("2. Search patient by ID");
System.out.println("3. Update patient details");
System.out.println("4. Delete patient");
System.out.println("5. Allocate bed to inpatient");
System.out.println("6. Release inpatient bed");
System.out.println("7. Display complete ward layout");
System.out.println("8. Display available beds");
System.out.println("9. Display occupied beds");
System.out.println("10. Generate patient report");
System.out.println("11. Generate bed occupancy report");
System.out.println("12. Sort and display patients");
System.out.println("13. Display system summary");
System.out.println("0. Exit");

System.out.println("--------------------------------------------");
}

private void registerPatient() {

System.out.println("\n--- Register Patient ---");

String id = readText("Patient ID: ");
String firstName = readText("First name: ");
String lastName = readText("Last name: ");
int age = readInt("Age: ");
String gender = readText("Gender: ");
String condition = readText("Medical condition: ");

PatientCategory category = readCategory();

Patient patient;

if (category == PatientCategory.INPATIENT) {

int ward = readInt("Ward number: ");

patient = new Inpatient(
id,
firstName,
lastName,
age,
gender,
condition,
ward
);

} else {

patient = new Patient(
id,
firstName,
lastName,
age,
gender,
condition,
category
);
}

manager.registerPatient(patient);

System.out.println(
"Patient registered successfully."
);
}

private void searchPatient() {

Patient patient = manager.findPatient(
readText("Enter Patient ID: ")
);

if (patient == null) {

System.out.println(
"Patient not found."
);

} else {

System.out.println(
patient.displayDetails()
);
}
}

private void updatePatient() {

String id = readText(
"Enter Patient ID to update: "
);

String firstName = readText(
"New first name: "
);

String lastName = readText(
"New last name: "
);

int age = readInt("New age: ");

String gender = readText(
"New gender: "
);

String condition = readText(
"New medical condition: "
);

manager.updatePatient(
id,
firstName,
lastName,
age,
gender,
condition
);

System.out.println(
"Patient updated successfully."
);
}

private void deletePatient() {

String id = readText(
"Enter Patient ID to delete: "
);

manager.deletePatient(id);

System.out.println(
"Patient deleted successfully."
);
}

private void allocateBed() {

String id = readText(
"Enter inpatient Patient ID: "
);

System.out.println(
"1. Allocate first available bed"
);

System.out.println(
"2. Choose a specific available bed"
);

int choice = readInt("Choice: ");

if (choice == 1) {

manager.allocateBed(id);

} else if (choice == 2) {

manager.allocateSpecificBed(
id,
readText(
"Bed number (e.g. B01): "
)
);

} else {

throw new IllegalArgumentException(
"Invalid bed allocation option."
);
}

Patient patient = manager.findPatient(id);

Inpatient inpatient = (Inpatient) patient;

System.out.println(
"Bed allocated successfully: "
+ inpatient.getBedNumber()
);
}

private void releaseBed() {

String id = readText(
"Enter inpatient Patient ID: "
);

manager.releaseBed(id);

System.out.println(
"Bed released successfully."
);
}

private void displayBeds(boolean available) {

List beds;

if (available) {
beds = manager.getAvailableBeds();
} else {
beds = manager.getOccupiedBeds();
}

if (available) {

System.out.println(
"\n--- Available Beds ---"
);

} else {

System.out.println(
"\n--- Occupied Beds ---"
);
}

if (beds.isEmpty()) {

System.out.println("None.");
return;
}

for (Bed bed : beds) {

System.out.println(
bed.display()
);
}
}

private void displaySortedPatients() {

System.out.println("\nSort by:");
System.out.println("1. Surname");
System.out.println("2. Patient ID");

int choice = readInt("Choice: ");

List patients;

if (choice == 1) {

patients =
manager.getPatientsSortedBySurname();

} else if (choice == 2) {

patients =
manager.getPatientsSortedById();

} else {

System.out.println(
"Invalid sorting option."
);

return;
}

if (patients.isEmpty()) {

System.out.println(
"No patients registered."
);

return;
}

for (Patient patient : patients) {

System.out.println(
patient.displayDetails()
);
}
}

private void displaySummary() {

System.out.println(
"\n--- System Summary ---"
);

System.out.println(
"Total patients: "
+ manager.getPatients().size()
);

System.out.println(
"Inpatients: "
+ manager.countCategory(
PatientCategory.INPATIENT
)
);

System.out.println(
"Outpatients: "
+ manager.countCategory(
PatientCategory.OUTPATIENT
)
);

System.out.println(
"Emergency: "
+ manager.countCategory(
PatientCategory.EMERGENCY
)
);

System.out.println(
"Occupied beds: "
+ manager.getOccupiedBedCount()
);

System.out.println(
"Available beds: "
+ manager.getAvailableBedCount()
);

System.out.printf(
"Occupancy: %.2f%%%n",
manager.getOccupancyPercentage()
);
}

private PatientCategory readCategory() {

while (true) {

System.out.println(
"Patient category:"
);

PatientCategory[] categories =
PatientCategory.values();

for (int i = 0;
i < categories.length;
i++) {

System.out.println(
(i + 1)
+ ". "
+ categories[i]
);
}

int choice = readInt("Choice: ");

if (choice >= 1
&& choice <= categories.length) {

return categories[choice - 1];
}

System.out.println(
"Invalid category."
);
}
}

private int readInt(String message) {

while (true) {

System.out.print(message);

String input =
scanner.nextLine().trim();

try {

return Integer.parseInt(input);

} catch (NumberFormatException ex) {

System.out.println(
"Please enter a valid whole number."
);
}
}
}

private String readText(String message) {

while (true) {

System.out.print(message);

String input =
scanner.nextLine().trim();

if (!input.isEmpty()) {
return input;
}

System.out.println(
"This field cannot be empty."
);
}
}
}
    
}
