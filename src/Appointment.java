public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String room, String time, String date) {
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public AppointmentDetails getDetails() {
        return details;
    }
    public void displayinfo(){
        System.out.println(this);
    }
    @Override
    public String toString(){
        String patientName= (patient!=null) ? patient.getName() : "None";
        String doctotName=(doctor!=null) ? doctor.getName() : "None";
        String doctorSpec=(doctor!=null) ? doctor.getSpecialization() : "None";
        return "Appointment[ patient= " + patientName + ", doctor name= " + doctotName+ ", doctor specialization" + doctorSpec + ", details "+ details;
    }
}
