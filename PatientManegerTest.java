/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.medicare;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
/**
 *
 * @author Student
 */
public class PatientManegerTest {
   
private PatientManager manager;
private Inpatient inpatient;
private Patient outpatient;

@BeforeEach
void setUp() {

manager = new PatientManager();


inpatient = new Inpatient(
        "P001",
                "Ama",
                "Zulu",
                30,
                "Female",
                "Asthma",
                1
);


outpatient = new Patient(
"P002",
                "Bongani",
                "Dlamini",
                25,
                "Male",
                "Check-up",
                PatientCategory.OUTPATIENT
);

manager.registerPatient(inpatient);
manager.registerPatient(outpatient);
}

@Test
void registerAndSearchPatient() {

assertEquals(
inpatient,
manager.findPatient("P001")
);

assertEquals(
"Zulu"
manager.findPatient("P001")
.getLastName()
);
}

@Test
void duplicatePatientIdIsRejected() {

assertThrows(
IllegalArgumentException.class,
() -> manager.registerPatient(
new Patient(
"P001",
"Other",
"Person",
20,
"Male",
"Flu",
PatientCategory.EMERGENCY
)
)
);
}

@Test
void updatePatientChangesDetails() {

manager.updatePatient(
"P001",
"Amina"
"Mokoena"
31,
"Female",
"Improved asthma"
);

Patient found =
manager.findPatient("P001");

assertEquals(
"Amina"
found.getFirstName()
);

assertEquals(
"Mokoena",
found.getLastName()
);

assertEquals(
31,
found.getAge()
);
}

@Test
void deletePatientRemovesRecord() {

manager.deletePatient("P002");

assertNull(
manager.findPatient("P002")
);
}

@Test
void allocateBedToInpatient() {

manager.allocateBed("P001");

assertEquals(
"B01",
inpatient.getBedNumber()
);

assertEquals(
1,
manager.getOccupiedBedCount()
);

assertEquals(
19,
manager.getAvailableBedCount()
);
}

@Test
void outpatientCannotReceiveBed() {

assertThrows(
IllegalArgumentException.class,
() -> manager.allocateBed("P002")
);
}

@Test
void occupiedBedCannotBeAllocatedTwice() {

manager.allocateSpecificBed(
"P001",
"B05"
);

Inpatient second = new Inpatient(
"P003",
"Chris",
"Naidoo",
40,
"Male",
"Injury",
1
);

manager.registerPatient(second);

assertThrows(
IllegalStateException.class,
() -> manager.allocateSpecificBed(
"P003",
"B05"
)
);
}

@Test
void releaseBedMakesItAvailableAgain() {

manager.allocateSpecificBed(
"P001",
"B05"
);

manager.releaseBed("P001");

assertEquals(
"Not Allocated",
inpatient.getBedNumber()
);

assertFalse(
manager.findBed("B05")
.isOccupied()
);

assertEquals(
20,
manager.getAvailableBedCount()
);
}

@Test
void wardHasExactlyTwentyBedsInFourByFiveArray() {

assertEquals(
4,
manager.getWardBeds().length
);

assertEquals(
5,
manager.getWardBeds()[0].length
);

assertEquals(
20,
manager.getTotalBeds()
);
}

@Test
void occupancyPercentageIsCalculatedCorrectly() {

manager.allocateSpecificBed(
"P001",
"B01"
);

assertEquals(
5.0,
manager.getOccupancyPercentage(),
0.001
);
}
}
    
}
