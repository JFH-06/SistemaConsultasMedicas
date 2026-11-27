package persons;

import containers.LinkedList;

public class Patient extends Person{
    private String vitalSigns;
    private LinkedList<String>medicalHistory;


    public Patient(String id, String name, String phone){
        super(id, name, phone);
        this.vitalSigns = "pending";
        this.medicalHistory = new LinkedList<>();
    }

    public String getVitalSigns(){return vitalSigns;}

    public void setVitalSigns(String vitalString){this.vitalSigns = vitalString;}

    public void addVisitRecord(String visit){medicalHistory.add(visit);}

    public void printMedicalHistory(){
        System.out.println("Historial clínico de " + name + " [" + id + "]:");
        medicalHistory.printAll();
    }

    @Override 
    public String toString() {
        return super.toString() + " | Signos: " + vitalSigns;
    }
}
