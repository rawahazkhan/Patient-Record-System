// Parent Class 
class Person {  
    protected String name;  
    protected int age;  
    String gender; 
    
    // Getters and Setters 
    public String getName() { 
        return name; 
    } 
    
    public void setName(String name) { 
        this.name = name; 
    } 
    
    public int getAge() { 
        return age; 
    } 
    
    public void setAge(int age) { 
        this.age = age; 
    } 
    
    public String getGender() { 
        return gender; 
    } 
    
    public void setGender(String gender) { 
        this.gender = gender; 
    } 
} 

// Child Class  
class Patient extends Person {  
    String patientID;  
    String disease;  
    String admissionDate; 
    
    // Getters and Setters 
    public String getPatientID() { 
        return patientID; 
    } 
    
    public void setPatientID(String patientID) { 
        this.patientID = patientID; 
    } 
    
    public String getDisease() { 
        return disease; 
    } 
    
    public void setDisease(String disease) { 
        this.disease = disease; 
    } 
    
    public String getAdmissionDate() { 
        return admissionDate; 
    } 
    
    public void setAdmissionDate(String admissionDate) { 
        this.admissionDate = admissionDate; 
    } 
    
    // Methods 
    public void admit() { 
        System.out.println("Patient " + name + " admitted on " + admissionDate); 
    } 
    
    public void discharge() { 
        System.out.println("Patient " + name + " discharged."); 
    } 
    
    public void displayInfo() { 
        System.out.println("***** Patient Information *****"); 
        System.out.println("- Name: " + name); 
        System.out.println("- Patient ID: " + patientID); 
        System.out.println("- Disease: " + disease); 
        System.out.println("- Admission Date: " + admissionDate); 
    } 
} 

// Child Class 
class InPatient extends Patient {  
    int roomNumber;  
    int daysAdmitted; 
    
    // Getters and Setters 
    public int getRoomNumber() { 
        return roomNumber; 
    } 
    
    public void setRoomNumber(int roomNumber) { 
        this.roomNumber = roomNumber; 
    } 
    
    public int getDaysAdmitted() { 
        return daysAdmitted; 
    } 
    
    public void setDaysAdmitted(int daysAdmitted) { 
        this.daysAdmitted = daysAdmitted; 
    } 
    
    // Method to display InPatient's details 
    public void displayInPatientInfo() { 
        displayInfo(); 
        System.out.println("- Room Number: " + roomNumber); 
        System.out.println("- Days Admitted: " + daysAdmitted); 
    } 
} 

// Child Class 
class OutPatient extends Patient {  
    String appointmentDate;  
    String consultingDoctor; 
    
    // Getters and Setters 
    public String getAppointmentDate() { 
        return appointmentDate; 
    } 
    
    public void setAppointmentDate(String appointmentDate) { 
        this.appointmentDate = appointmentDate; 
    } 
    
    public String getConsultingDoctor() { 
        return consultingDoctor; 
    } 
    
    public void setConsultingDoctor(String consultingDoctor) { 
        this.consultingDoctor = consultingDoctor; 
    } 
    
    // Method to display OutPatient's details 
    public void displayOutPatientInfo() { 
        displayInfo(); 
        System.out.println("- Appointment Date: " + appointmentDate); 
        System.out.println("- Consulting Doctor: " + consultingDoctor); 
    }  
} 

public class PatientRecordSystem {  
    public static void main(String[] args) {  
        // Object for InPatient  
        InPatient inPatient = new InPatient(); 
        inPatient.setName("Aysha");  
        inPatient.setAge(30);  
        inPatient.setGender("Female");  
        inPatient.setPatientID("IP123");  
        inPatient.setDisease("Flu");  
        inPatient.setAdmissionDate("01-05-2025"); 
        inPatient.setRoomNumber(123);  
        inPatient.setDaysAdmitted(5);  
        inPatient.admit();  
        inPatient.displayInPatientInfo(); 
        
        // Object for OutPatient 
        OutPatient outPatient = new OutPatient(); 
        outPatient.setName("Zara"); 
        outPatient.setAge(25); 
        outPatient.setGender("Female"); 
        outPatient.setPatientID("OP456"); 
        outPatient.setDisease("Stomach ache"); 
        outPatient.setAdmissionDate("02-05-2025"); 
        outPatient.setAppointmentDate("05-05-2025"); 
        outPatient.setConsultingDoctor("Dr. Ahmed"); 
        outPatient.displayOutPatientInfo(); 
    } 
} 

/* --------------- 
 *  Code by RZK 
 *  SE-241023 
 *  
 */ 