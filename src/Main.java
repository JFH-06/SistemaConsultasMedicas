import java.util.Scanner;
import persons.Patient;
import persons.employees.Doctor;
import persons.employees.Employee;
import persons.employees.Nurse;
import persons.employees.Secretary;

public class Main {
    public static void main(String[] args) {
        ClinicManager clinic = new ClinicManager();
        Scanner sc = new Scanner(System.in);

        // --- Datos iniciales de prueba (Oficina Oftálmica en Mayagüez) ---
        seedInitialData(clinic);

        int option = -1;
        while (option != 0) {
            clinic.printDoctorsDashboard();
            printMenu();
            System.out.print("Seleccione una opción: ");
            String input = sc.nextLine().trim();

            try {
                option = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor ingrese un número del menú.");
                continue;
            }

            switch (option) {
                case 1: // Registrar nuevo paciente (ID automático)
                    String pId = clinic.generatePatientId();
                    System.out.print("Nombre completo: ");
                    String pName = sc.nextLine().trim();
                    System.out.print("Teléfono: ");
                    String pPhone = sc.nextLine().trim();
                    clinic.registerPatient(new Patient(pId, pName, pPhone));
                    break;

                case 2: // Registrar nuevo empleado
                    System.out.print("Tipo de empleado (1 = Médico, 2 = Enfermero/a, 3 = Secretario/a): ");
                    String empType = sc.nextLine().trim();
                    System.out.print("ID del empleado (ej. E-201): ");
                    String eId = readId(sc, "ID del empleado (ej. E-201): ");
                    System.out.print("Nombre completo: ");
                    String eName = sc.nextLine().trim();
                    System.out.print("Teléfono: ");
                    String ePhone = sc.nextLine().trim();

                    if ("1".equals(empType)) {
                        System.out.print("Especialidad (Oftalmólogo general / pediátrico / Neurooftalmólogo / Retinólogo): ");
                        String spec = sc.nextLine().trim();
                        clinic.registerEmployee(new Doctor(eId, eName, ePhone, spec));
                    } else if ("2".equals(empType)) {
                        clinic.registerEmployee(new Nurse(eId, eName, ePhone));
                    } else if ("3".equals(empType)) {
                        clinic.registerEmployee(new Secretary(eId, eName, ePhone));
                    } else {
                        System.out.println("Tipo de empleado no válido.");
                    }
                    break;

                case 3: // Concertar una cita (ID automático)
                    String appId = clinic.generateAppointmentId();
                    System.out.print("ID del paciente: ");
                    String appPatId = readId(sc, "ID del paciente: ");
                    System.out.print("ID del médico: ");
                    String appDocId = readId(sc, "ID del médico: ");
                    System.out.print("Fecha (YYYY-MM-DD, ej. 2026-11-27): ");
                    String date = sc.nextLine().trim();
                    System.out.print("Hora (ej. 02:00 PM): ");
                    String time = sc.nextLine().trim();
                    clinic.scheduleAppointment(appId, appPatId, appDocId, date, time);
                    break;

                case 4: // Cancelar una cita
                    System.out.print("ID de la cita a cancelar: ");
                    String cancelId = readId(sc, "ID de la cita a cancelar: ");
                    clinic.cancelAppointment(cancelId);
                    break;

                case 5: // Buscar paciente o empleado por ID
                    System.out.print("Buscar (1 = Paciente, 2 = Empleado): ");
                    String searchType = sc.nextLine().trim();
                    System.out.print("Ingrese ID: ");
                    String searchId = readId(sc, "Ingrese ID: ");
                    if ("1".equals(searchType)) {
                        Patient foundPat = clinic.findPatientById(searchId);
                        System.out.println(foundPat != null ? "Encontrado: " + foundPat : "Paciente no encontrado.");
                    } else {
                        Employee foundEmp = clinic.findEmployeeById(searchId);
                        System.out.println(foundEmp != null ? "Encontrado: " + foundEmp : "Empleado no encontrado.");
                    }
                    break;

                case 6: // Añadir paciente a la fila de espera (FIFO)
                    System.out.print("ID del paciente para entrar en espera: ");
                    String waitId = readId(sc, "ID del paciente para entrar en espera: ");
                    clinic.addToWaitingQueue(waitId);
                    break;

                case 7: // Asignar siguiente paciente en espera a un médico (y tomar signos vitales)
                    System.out.print("ID del médico disponible: ");
                    String assignDocId = readId(sc, "ID del médico disponible: ");
                    System.out.print("Signos vitales tomados por enfermería (ej. PA 120/80, Agudeza 20/40): ");
                    String vitals = sc.nextLine().trim();
                    clinic.assignPatientToDoctor(assignDocId, vitals);
                    break;

                case 8: // Registrar visita médica (finaliza consulta)
                    System.out.print("ID del médico que finaliza la consulta: ");
                    String finishDocId = readId(sc, "ID del médico que finaliza la consulta: ");
                    System.out.print("Diagnóstico y tratamiento: ");
                    String diagnosis = sc.nextLine().trim();
                    clinic.registerMedicalVisit(finishDocId, diagnosis);
                    break;

                case 9: // Mostrar historia clínica del paciente
                    System.out.print("ID del paciente: ");
                    String histId = readId(sc, "ID del paciente: ");
                    clinic.showPatientHistory(histId);
                    break;

                case 10: // Buscar médico por especialidad
                    System.out.print("Especialidad a buscar: ");
                    String specSearch = sc.nextLine().trim();
                    clinic.findDoctorsBySpecialty(specSearch);
                    break;

                case 11: // Mostrar pacientes en espera
                    clinic.showWaitingPatients();
                    break;

                case 12: // Mostrar médicos disponibles
                    clinic.showAvailableDoctors();
                    break;

                case 13: // Mostrar citas de una fecha (hoy)
                    System.out.print("Fecha a consultar (ej. 2026-11-27): ");
                    String queryDate = sc.nextLine().trim();
                    clinic.showAppointmentsForDate(queryDate);
                    break;

                case 14: // Ver última consulta completada (Stack LIFO)
                    clinic.showMostRecentVisit();
                    break;

                case 15: // Eliminar un médico
                    System.out.print("ID del médico a eliminar: ");
                    String remDocId = readId(sc, "ID del médico a eliminar: ");
                    clinic.removeDoctor(remDocId);
                    break;

                case 0:
                    System.out.println("Cerrando sistema de consultas médicas. ¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción no reconocida. Intente nuevamente.");
            }
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n=======================================================");
        System.out.println("   CLÍNICA OFTÁLMICA DE MAYAGÜEZ - MENÚ PRINCIPAL");
        System.out.println("=======================================================");
        System.out.println("  1. Registrar nuevo paciente");
        System.out.println("  2. Registrar nuevo empleado (Médico/Enfermero/Secretario)");
        System.out.println("  3. Hacer una cita");
        System.out.println("  4. Cancelar una cita");
        System.out.println("  5. Buscar paciente o empleado por ID");
        System.out.println("  6. Añadir paciente a la fila de espera (FIFO)");
        System.out.println("  7. Asignar paciente en espera a un médico (Toma de signos)");
        System.out.println("  8. Registrar visita médica (Completar consulta)");
        System.out.println("  9. Mostrar historia clínica de un paciente");
        System.out.println(" 10. Buscar médico por especialidad");
        System.out.println(" 11. Mostrar todos los pacientes en espera");
        System.out.println(" 12. Mostrar médicos disponibles");
        System.out.println(" 13. Mostrar citas de hoy");
        System.out.println(" 14. Ver última visita completada (Stack LIFO)");
        System.out.println(" 15. Eliminar un médico");
        System.out.println("  0. Salir");
        System.out.println("=======================================================");
    }

    private static String readId(Scanner sc, String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim().toUpperCase();
    }

    private static void seedInitialData(ClinicManager clinic) {
        System.out.println("Cargando datos iniciales de la clínica...");
        // Médicos (4 especialidades requeridas)
        clinic.registerEmployee(new Doctor("D-01", "Carlos Rivera", "787-555-0101", "Oftalmólogo general"));
        clinic.registerEmployee(new Doctor("D-02", "María González", "787-555-0102", "Oftalmólogo pediátrico"));
        clinic.registerEmployee(new Doctor("D-03", "Javier Morales", "787-555-0103", "Neurooftalmólogo"));
        clinic.registerEmployee(new Doctor("D-04", "Elena Vázquez", "787-555-0104", "Retinólogo"));

        // Enfermero y Secretaria
        clinic.registerEmployee(new Nurse("N-01", "Sofía Ortiz", "787-555-0201"));
        clinic.registerEmployee(new Secretary("S-01", "Luis Méndez", "787-555-0301"));

        // Pacientes iniciales
       String p1 = clinic.generatePatientId(); // P-101
        String p2 = clinic.generatePatientId(); // P-102
        String p3 = clinic.generatePatientId(); // P-103
        clinic.registerPatient(new Patient(p1, "Ana Torres", "787-555-1001"));
        clinic.registerPatient(new Patient(p2, "Pedro Santos", "787-555-1002"));
        clinic.registerPatient(new Patient(p3, "Camila Ramos", "787-555-1003"));

        // Citas iniciales para hoy
        clinic.scheduleAppointment(clinic.generateAppointmentId(), p1, "D-01", "2026-11-27", "09:00 AM");
        clinic.scheduleAppointment(clinic.generateAppointmentId(), p2, "D-04", "2026-11-27", "10:30 AM");

        // Pacientes en sala de espera
        clinic.addToWaitingQueue(p1);
        clinic.addToWaitingQueue(p2);
        System.out.println("Datos cargados exitosamente.\n");
    }
}
