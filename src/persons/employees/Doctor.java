package persons.employees;

import java.util.HashSet;
import java.util.Set;

public class Doctor extends Employee{

    private String speciality;
    private boolean availability;
    private Set<String> traetedPatientIds;

    public Doctor(String id, String name, String phone, String role, String speciality){
        super(id, name, phone, "Oftalmologo");
        this.speciality = speciality;
        this.availability = true;
        this.traetedPatientIds = new HashSet<>();
    }

    public String getSpeciality(){return speciality;}

    public boolean isAvailable(){return availability;}

    public void setAvailability(boolean availability){this.availability = availability;}

    public void addTreatedPatient(String patientId) {
        traetedPatientIds.add(patientId);
    }

    public int getTotalUniquePatients(){
        return traetedPatientIds.size();
    }

    @Override
    public String toString() {
        String status = availability ? "DISPONIBLE" : "OCUPADO";
        return super.toString() + " | Especialidad: " + speciality + " [" + status + "]";
    }

}
