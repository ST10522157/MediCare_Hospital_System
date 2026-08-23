/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.medicare;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 *
 * @author Student
 */
public class PatientManager {
    

private static final int ROWS = 4;
private static final int COLUMNS = 5;

private final ArrayList patients;
private final Bed[][] wardBeds;

public PatientManager() {

patients = new ArrayList<>();
wardBeds = new Bed[ROWS][COLUMNS];

int bedNumber = 1;

for (int row = 0; row < ROWS; row++) {

for (int column = 0; column < COLUMNS; column++) {

String number =
String.format("B%02d", bedNumber);

wardBeds[row][column] =
new Bed(number);

bedNumber++;
}
}
}

// Register a new patient
public void registerPatient(Patient patient) {

if (patient == null) {
throw new IllegalArgumentException(
"Patient cannot be null."
);
}

if (findPatient(patient.getPatientId()) != null) {
throw new IllegalArgumentException(
"Patient ID already exists."
);
}

patients.add(patient);
}

// Search for a patient by ID
public Patient findPatient(String patientId) {

if (patientId == null) {
return null;
}

for (Patient patient : patients) {

if (patient.getPatientId()
.equalsIgnoreCase(patientId.trim())) {

return patient;
}
}

return null;
}

// Update patient details
public void updatePatient(
String patientId,
String firstName,
String lastName,
int age,
String gender,
String medicalCondition) {

Patient patient = requirePatient(patientId);

patient.setFirstName(firstName);
patient.setLastName(lastName);
patient.setAge(age);
patient.setGender(gender);
patient.setMedicalCondition(medicalCondition);
}

// Delete a patient
public void deletePatient(String patientId) {

Patient patient = requirePatient(patientId);

if (patient instanceof Inpatient) {
releaseBed((Inpatient) patient);
}

patients.remove(patient);
}

// Return a copy of all patients
public List getPatients() {
return new ArrayList<>(patients);
}

// Sort patients by surname
public List getPatientsSortedBySurname() {

ArrayList sorted =
new ArrayList<>(patients);

sorted.sort(
Comparator.comparing(
Patient::getLastName,
String.CASE_INSENSITIVE_ORDER
).thenComparing(
Patient::getFirstName,
String.CASE_INSENSITIVE_ORDER
)
);

return sorted;
}

// Sort patients by Patient ID
public List getPatientsSortedById() {

ArrayList sorted =
new ArrayList<>(patients);

sorted.sort(
Comparator.comparing(
Patient::getPatientId,
String.CASE_INSENSITIVE_ORDER
)
);

return sorted;
}

// Allocate the first available bed
public void allocateBed(String patientId) {

Patient patient =
requirePatient(patientId);

if (!(patient instanceof Inpatient)) {

throw new IllegalArgumentException(
"Only Inpatient patients may be allocated a hospital bed."
);
}

Inpatient inpatient =
(Inpatient) patient;

if (!"Not Allocated".equalsIgnoreCase(
inpatient.getBedNumber())) {

throw new IllegalStateException(
"Patient already has bed "
+ inpatient.getBedNumber()
+ "."
);
}

Bed bed = firstAvailableBed();

if (bed == null) {

throw new IllegalStateException(
"No beds are currently available."
);
}

bed.allocateTo(inpatient.getPatientId());

inpatient.setBedNumber(
bed.getBedNumber()
);
}

// Allocate a specific bed
public void allocateSpecificBed(
String patientId,
String bedNumber) {

Patient patient =
requirePatient(patientId);

if (!(patient instanceof Inpatient)) {

throw new IllegalArgumentException(
"Only Inpatient patients may be allocated a hospital bed."
);
}

Inpatient inpatient =
(Inpatient) patient;

if (!"Not Allocated".equalsIgnoreCase(
inpatient.getBedNumber())) {

throw new IllegalStateException(
"Patient already has bed "
+ inpatient.getBedNumber()
+ "."
);
}

Bed bed = findBed(bedNumber);

if (bed == null) {

throw new IllegalArgumentException(
"Bed " + bedNumber + " does not exist."
);
}

if (bed.isOccupied()) {

throw new IllegalStateException(
"Bed " + bedNumber
+ " is already occupied."
);
}

bed.allocateTo(
inpatient.getPatientId()
);

inpatient.setBedNumber(
bed.getBedNumber()
);
}

// Release an inpatient's bed
public void releaseBed(String patientId) {

Patient patient =
requirePatient(patientId);

if (!(patient instanceof Inpatient)) {

throw new IllegalArgumentException(
"Only Inpatient patients can have a hospital bed released."
);
}

releaseBed((Inpatient) patient);
}

private void releaseBed(Inpatient inpatient) {

String bedNumber =
inpatient.getBedNumber();

if ("Not Allocated".equalsIgnoreCase(
bedNumber)) {

return;
}

Bed bed = findBed(bedNumber);

if (bed != null) {
bed.release();
}

inpatient.setBedNumber(
"Not Allocated"
);
}

// Find a particular bed
public Bed findBed(String bedNumber) {

if (bedNumber == null) {
return null;
}

for (Bed[] row : wardBeds) {

for (Bed bed : row) {

if (bed.getBedNumber()
.equalsIgnoreCase(
bedNumber.trim())) {

return bed;
}
}
}

return null;
}

// Return the 4 x 5 bed array
public Bed[][] getWardBeds() {
return wardBeds;
}

// Get all available beds
public List getAvailableBeds() {

ArrayList available =
new ArrayList<>();

for (Bed[] row : wardBeds) {

for (Bed bed : row) {

if (!bed.isOccupied()) {
available.add(bed);
}
}
}

return available;
}

// Get all occupied beds
public List getOccupiedBeds() {

ArrayList occupied =
new ArrayList<>();

for (Bed[] row : wardBeds) {

for (Bed bed : row) {

if (bed.isOccupied()) {
occupied.add(bed);
}
}
}

return occupied;
}

// Total number of beds
public int getTotalBeds() {
return ROWS * COLUMNS;
}

// Number of occupied beds
public int getOccupiedBedCount() {
return getOccupiedBeds().size();
}

// Number of available beds
public int getAvailableBedCount() {
return getAvailableBeds().size();
}

// Calculate occupancy percentage
public double getOccupancyPercentage() {

return (getOccupiedBedCount() * 100.0)
/ getTotalBeds();
}

// Count patients by category
public long countCategory(
PatientCategory category) {

return patients.stream()
.filter(p ->
p.getCategory() == category)
.count();
}

// Generate patient report
public String generatePatientReport() {

StringBuilder report =
new StringBuilder();

report.append(
"\n===== MEDICARE PATIENT REPORT =====\n"
);

report.append(
"Total registered patients: "
).append(
patients.size()
).append('\n');

for (Patient patient :
getPatientsSortedBySurname()) {

report.append(
patient.displayDetails()
).append('\n');
}

report.append(
"===================================\n"
);

return report.toString();
}

// Generate bed occupancy report
public String generateBedOccupancyReport() {

StringBuilder report =
new StringBuilder();

report.append(
"\n===== MEDICARE BED OCCUPANCY REPORT =====\n"
);

report.append(
"Total beds: "
).append(
getTotalBeds()
).append('\n');

report.append(
"Occupied beds: "
).append(
getOccupiedBedCount()
).append('\n');

report.append(
"Available beds: "
).append(
getAvailableBedCount()
).append('\n');

report.append(
String.format(
"Occupancy: %.2f%%%n",
getOccupancyPercentage()
)
);

report.append("\nAvailable: ");

for (Bed bed :
getAvailableBeds()) {

report.append(
bed.getBedNumber()
).append(' ');
}

report.append("\nOccupied: ");

for (Bed bed :
getOccupiedBeds()) {

report.append(
bed.getBedNumber()
).append(' ');
}

report.append(
"\n=========================================\n"
);

return report.toString();
}

// Display the 4 x 5 ward layout
public String displayWardLayout() {

StringBuilder layout =
new StringBuilder();

layout.append(
"\n========== WARD BED LAYOUT (4 x 5) ==========\n"
);

for (int row = 0;
row < wardBeds.length;
row++) {

for (int column = 0;
column < wardBeds[row].length;
column++) {

Bed bed =
wardBeds[row][column];

String state =
bed.isOccupied()
? "X"
: "O";

layout.append(
String.format(
"%-10s",
bed.getBedNumber()
+ "["
+ state
+ "]"
)
);
}

layout.append('\n');
}

layout.append(
"O = Available, X = Occupied\n"
);

layout.append(
"==============================================\n"
);

return layout.toString();
}

// Find the first available bed
public Bed firstAvailableBed() {

for (Bed[] row : wardBeds) {

for (Bed bed : row) {

if (!bed.isOccupied()) {
return bed;
}
}
}

return null;
}

// Make sure the patient exists
private Patient requirePatient(
String patientId) {

Patient patient =
findPatient(patientId);

if (patient == null) {

throw new IllegalArgumentException(
"Patient "
+ patientId
+ " was not found."
);
}

return patient;
}
}
    
}
