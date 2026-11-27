import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import persons.Patient;
import persons.employees.Doctor;

public class MedicalVisit {
    private Patient patient;
    private Doctor doctor;
    private String vitalSigns;
    private String diagnosis;
    private String timestamp;

    public MedicalVisit(Patient patient, Doctor doctor, String diagnosis){
        this.patient = patient;
        this.doctor = doctor;
        this.vitalSigns = patient.getVitalSigns();
        this.diagnosis = diagnosis;
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        this.timestamp = LocalDateTime.now().format(fmt);
    }

    public Patient getPatient(){ return patient;}

    public Doctor getDoctor(){ return doctor;}

    public String getVitalSigns(){ return vitalSigns;}

    public String getDiagnosis(){ return diagnosis;}

    public String getTimestamp(){ return timestamp;}

    @Override 
    public String toString(){
        return "[" + timestamp + "] Paciente: " + patient.getName() + " (" + patient.getId() + ")"
                + " | Dr. " + doctor.getName() + " (" + doctor.getSpeciality() + ")"
                + " | Signos: " + vitalSigns
                + " | Diagnóstico: " + diagnosis;
    }
}
