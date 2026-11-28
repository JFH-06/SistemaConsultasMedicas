import containers.Queue;
import containers.Stack;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import persons.Patient;
import persons.employees.Doctor;
import persons.employees.Employee;

public class ClinicManager {
    private Map<String, Patient> activePatientsByDoctorId;
    private Map<String, Patient> patientsById;
    private Map<String, Employee> employeesById;
    private List<Doctor> doctors;
    private Queue<Patient> waitingQueue;
    private Stack<MedicalVisit> recentVisits;
    private Map<String, Appointment> appointmentsById;
    private List<Appointment> allAppointments;
    private int nextPatientNumber = 101;
    private int nextAppointmentNumber = 101;


    public ClinicManager(){
        this.patientsById = new HashMap<>();
        this.employeesById = new HashMap<>();
        this.doctors = new ArrayList<>();
        this.waitingQueue = new Queue<>();
        this.recentVisits = new Stack<>();
        this.appointmentsById = new HashMap<>();
        this.allAppointments = new ArrayList<>();
        this.activePatientsByDoctorId = new HashMap<>();
    }

    // parte 1 de rubrica 
    public boolean registerPatient(Patient patient){

        if(patientsById.containsKey(patient.getId())){
            System.out.println("Error: Ya existe un paciente con ID " + patient.getId());            
            return false;
        }
        
        patientsById.put(patient.getId(), patient);
        System.out.println("Paciente registrado: " + patient.getName() + " [" + patient.getId() + "]");
        return true;
    }

    //parte 5 como es algo similar lo puse aqui
    public Patient findPatientById(String id){
        return patientsById.get(id);
    }

    //part 2
    public boolean registerEmployee(Employee employee){
        
        if(employeesById.containsKey(employee.getId())){
            System.out.println("Error: Ya existe un empleado con ID " + employee.getId());
            return false;
        }
        employeesById.put(employee.getId(), employee);
        if (employee instanceof Doctor) {
            doctors.add((Doctor)employee);
        }
        System.out.println("Empleado resgistrado:" + employee);
        return true;
    }

    public boolean removeDoctor(String doctorId) {
        Employee emp = employeesById.get(doctorId);

        if (emp instanceof Doctor) {
            employeesById.remove(doctorId);
            doctors.remove(emp);
            System.out.println("Medico eliminado:" + emp.getName());
            return true;
        }
        System.out.println("Error: No se encontró un médico con ID " + doctorId);
        return false;
    }
    public Employee findEmployeeById(String id){
        return employeesById.get(id);
    }

    //parte 6
    public void addToWaitingQueue(String patientId) {
        Patient patient = patientsById.get(patientId);

        if (patient == null) {
            System.out.println("Error: Paciente no encontrado con ID " + patientId);
            return;
        }
        waitingQueue.enqueue(patient);
        System.out.println("Paciente añadido a la fila de espera: " + patient.getName());
    }

    //parte 11
    public void findDoctorsBySpecialty(String specialty) {
        System.out.println("\n--- Médicos con especialidad: " + specialty + " ---");
        boolean found = false;

        for (Doctor doc : doctors) {
            if (doc.getSpeciality().equalsIgnoreCase(specialty.trim())) {
                System.out.println("  • " + doc);
                found = true;
            }
        }
        if (!found) {
            System.out.println("  No se encontraron médicos con esa especialidad.");
        }
    }

    //parte 12
    public void showWaitingPatients() {
        System.out.println("\n--- Pacientes en Fila de Espera (" + waitingQueue.size() + ") ---");
        waitingQueue.printAll();
    }

    //parte 13
    public void showAvailableDoctors() {
        System.out.println("\n--- Médicos Disponibles ---");
        boolean found = false;
        
        for (Doctor doc : doctors) {
            if (doc.isAvailable()) {
                System.out.println("  • " + doc);
                found = true;
            }
        }
        if (!found) {
            System.out.println("  No hay médicos disponibles en este momento.");
        }
    }


    //part 3 
    public boolean scheduleAppointment(String appointmentId, String patientId, String doctorId, String date, String time) {
        
        if (appointmentsById.containsKey(appointmentId)) {
            System.out.println("Error: Ya existe una cita con ID " + appointmentId);
            return false;
        }
        Patient patient = patientsById.get(patientId);
        Employee emp = employeesById.get(doctorId);

        if (patient == null) {
            System.out.println("Error: Paciente no encontrado con ID " + patientId);
            return false;
        }
        if (!(emp instanceof Doctor)) {
            System.out.println("Error: Médico no encontrado con ID " + doctorId);
            return false;
        }

        Appointment appointment = new Appointment(appointmentId, patient, (Doctor) emp, date, time);
        appointmentsById.put(appointmentId, appointment);
        allAppointments.add(appointment);
        System.out.println("Cita concertada: " + appointment);
        
        return true;
    }

    //parte 4
    public boolean cancelAppointment(String appointmentId) {
        Appointment appointment = appointmentsById.get(appointmentId);
        
        if (appointment == null) {
            System.out.println("Error: No se encontró una cita con ID " + appointmentId);
            return false;
        }
        if ("CANCELADA".equalsIgnoreCase(appointment.getStatus())) {
            System.out.println("La cita " + appointmentId + " ya estaba cancelada.");
            return false;
        }
        appointment.setStatus("CANCELADA");
        System.out.println("Cita cancelada exitosamente: " + appointmentId);
        return true;
    }

    //parte 14]
    public void showAppointmentsForDate(String date) {
        System.out.println("\n--- Citas para la fecha: " + date + " ---");
        boolean found = false;
        
        for (Appointment app : allAppointments) {
            if (app.getDate().equals(date)) {
                System.out.println("  • " + app);
                found = true;
            }
        }
        if (!found) {
            System.out.println("  No hay citas registradas para esta fecha.");
        }
    }

    //parte 10 
    public void showPatientHistory(String patientId) {
        Patient patient = patientsById.get(patientId);
        
        if (patient == null) {
            System.out.println("Error: Paciente no encontrado con ID " + patientId);
            return;
        }
        System.out.println();
        patient.printMedicalHistory();
    }

    public void showMostRecentVisit() {
        System.out.println("\n--- Última Consulta Completada (Stack LIFO) ---");
        
        if (recentVisits.isEmpty()) {
            System.out.println("  No se han registrado visitas médicas todavía.");
            return;
        }
        System.out.println("  " + recentVisits.peek());
    }

    //parte 8
    public boolean assignPatientToDoctor(String doctorId, String vitalSigns) {
        
        if (waitingQueue.isEmpty()) {
            System.out.println("No hay pacientes en la fila de espera.");
            return false;
        }
        Employee emp = employeesById.get(doctorId);
        if (!(emp instanceof Doctor)) {
            System.out.println("Error: Médico no encontrado con ID " + doctorId);
            return false;
        }
        Doctor doctor = (Doctor) emp;
        if (!doctor.isAvailable()) {
            System.out.println("El Dr. " + doctor.getName() + " está ocupado atendiendo a otro paciente.");
            return false;
        }

        Patient patient = waitingQueue.dequeue();
        patient.setVitalSigns(vitalSigns);
        doctor.setAvailability(false);
        activePatientsByDoctorId.put(doctorId, patient);

        System.out.println("Paciente " + patient.getName() + " asignado al Dr. " + doctor.getName()
                + " | Signos registrados: " + vitalSigns);
        return true;
    }

    //parte 9
    public boolean registerMedicalVisit(String doctorId, String diagnosis) {
        Employee emp = employeesById.get(doctorId);
        
        if (!(emp instanceof Doctor)) {
            System.out.println("Error: Médico no encontrado con ID " + doctorId);
            return false;
        }
        Doctor doctor = (Doctor) emp;
        Patient patient = activePatientsByDoctorId.remove(doctorId);

        if (patient == null) {
            System.out.println("Error: El Dr. " + doctor.getName() + " no tiene un paciente asignado actualmente.");
            return false;
        }

        MedicalVisit visit = new MedicalVisit(patient, doctor, diagnosis);
        recentVisits.push(visit);
        patient.addVisitRecord(visit.toString());
        doctor.addTreatedPatient(patient.getId());

        doctor.setAvailability(true);
        System.out.println("Visita médica registrada exitosamente:\n  " + visit);
        return true;
    }

    //id automatico
    public String generatePatientId() {
        while (patientsById.containsKey("P-" + nextPatientNumber)) {
            nextPatientNumber++;
        }
        return "P-" + (nextPatientNumber++);
    }

    public String generateAppointmentId() {
        while (appointmentsById.containsKey("C-" + nextAppointmentNumber)) {
            nextAppointmentNumber++;
        }
        return "C-" + (nextAppointmentNumber++);
    }

    //dashboard doctores
    public void printDoctorsDashboard() {
        System.out.println("\n+-------------------------------------------------------------------------+");
        System.out.println("| ESTADO DE MÉDICOS EN CLÍNICA (DASHBOARD)                                |");
        System.out.println("+-------------------------------------------------------------------------+");
        if (doctors.isEmpty()) {
            System.out.println("|  No hay médicos registrados en el sistema.                              |");
        } else {
            for (Doctor doc : doctors) {
                String estado = doc.isAvailable() ? "DISPONIBLE" : "OCUPADO";
                System.out.printf("|  %-5s | Dr. %-18s | %-23s | %-10s |%n",
                        doc.getId(), doc.getName(), doc.getSpeciality(), estado);
            }
        }
        System.out.println("+-------------------------------------------------------------------------+");
    }
}





