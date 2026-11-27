import persons.Patient;
import persons.employees.Doctor;
public class Appointment {
    private String appointmentId;
    private Patient patient;
    private Doctor doctor; 
    private String date;
    private String time;
    private String status;

    public Appointment(String appointmentId, Patient patient, Doctor doctor, String date, String time ){
        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
        this.time = time;
        this.status = "Programed";
    }

    public String getAppointmentId(){return appointmentId;}

    public Patient getPatient(){return patient;}

    public Doctor getDoctor(){return doctor;}

    public String getTime(){return time;}

    public String getDate(){return date;}
    
    public String getStatus(){return status;}

    public void setStatus(String status){this.status = status;}

    @Override 
    public String toString(){
        return "[" + appointmentId + "] " + date + " " + time
                + " | Paciente: " + patient.getName() + " (" + patient.getId() + ")"
                + " | Dr. " + doctor.getName() + " (" + doctor.getSpeciality() + ")"
                + " | Estado: " + status;
    }

}
