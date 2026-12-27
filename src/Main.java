import com.sun.source.doctree.DocRootTree;

import javax.crypto.spec.DESedeKeySpec;
import javax.print.Doc;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Patient p1 = new Patient("Alice", 29, "astma", 120.0);
        Patient p2 = new Patient("Jahon", 25, "COVID-19", 340.0);
        Patient p3 = new Patient();

        Doctor d1= new Doctor("Carl", 45, "Cardiology", 9500.0);
        Doctor d2= new Doctor("Artem", 25, "Pulmonology", 12500.0);
        Doctor d3= new Doctor();

        Patient[] patients={p1,p2,p3};
        Doctor[] doctors={d1,d2,d3};

        Department cardioDept= new Department("Cardiology", new Doctor[]{d1,d2});
        Department therapyDept = new Department("Internal Medicine", new Doctor[]{d2});

        Department[] departments={cardioDept,therapyDept};

        Appointment a1= new Appointment(p1, d1, "room 303", "10-00","2026-01-23");
        Appointment a2= new Appointment(p2, d2,"room 304", "12-00", "2026-04-12");
        Appointment a3 = new Appointment(p3,d2, "room305", "09-00", "2026-02-45");
        Appointment[] appointments={a1,a2,a3};

        System.out.println("before change of spec: "+a2);
        d1.setSpecialization("Interval Medicine");
        System.out.println("after the change: " +a2);
        System.out.println("test of helper (d1 in Cardiology)  "+ cardioDept.containtDoctorByID(d1.getID()));
        System.out.println();

        Scanner input=new Scanner(System.in);

        boolean run=true;
        while(run){
            printMenu();
            int choice = readInt(input, "make a choice ");
            switch (choice){
                case 1->displaypatient(patients);
                case 2->displaydoc(doctors);
                case 3->displaydepdoc(departments);
                case 4->displayAP(appointments);
                case 5->FindPersonByID(input, patients, doctors);
                case 6->addPatientCharge(input, patients);
                case 7->payPatientBill(input, patients);
                case 8->updateDoctorSpect(input, doctors);
                case 0->{
                    run=false;
                    System.out.println("exit from program");
                }
                default -> System.out.println("error, make choice again");
            }
            System.out.println();

        }
        Person[] people={p1,d1,p2,d2,p3,d3};
        System.out.println("all people with massive person[}");
        for (int i=0; i<people.length; i++){
            people[i].displayinfo();
        }
        Billable billablePatient=p1;
        billablePatient.addCharge(2000);

        }
    private static void printMenu(){
        System.out.println("1 — Display all patients");
        System.out.println("2 — Display all doctors");
        System.out.println("3 — Display departments and their doctors.");
        System.out.println("4 — Display appointments and their details");
        System.out.println("5 — Find a person by ID.");
        System.out.println("6 — Add a patient charge");
        System.out.println("7 — Pay a patient bill");
        System.out.println("8 — Update a doctor’s specialization");
        System.out.println("0 — Exit.");
    }
    private static void displaypatient(Patient[] patients){
        for (Patient p: patients){
            p.displayinfo();
        }
    }
    private static void displaydoc(Doctor[] doctors){
        for(Doctor d: doctors){
            d.displayinfo();
        }
    }
    private static void displaydepdoc(Department[] departments){
        for(Department dept : departments){
            dept.displayinfo();
        }
    }
    private static void displayAP(Appointment[] appointments){
        for(Appointment ap : appointments){
            ap.displayinfo();
        }
    }
    private static void FindPersonByID(Scanner input, Patient[] patients, Doctor[] doctors){
        int id = readInt(input, "enter id ");
        Person found = findPerson(id, patients, doctors);
        if (found==null){
            System.out.println("errror person with id +" +id+ " not found");
        }
        else{
            System.out.println("found: ");
            found.displayinfo();
        }
    }
    private static void addPatientCharge(Scanner input, Patient[] patients){
        int id = readInt(input, "enter id ");

        Patient patient = findPatient(id, patients);

        if (patient==null){
            System.out.println("error, person with id "+ id+ " not found");
            return;
        }
        double amount=readDouble(input,"enter your amount ");

        if(patient.addCharge(amount)){
            System.out.println("congrats, balance updated to " + patient.getOutstandingBalance());
        }
        else{
            System.out.println("error, incorrect amount, balance is not changing");
        }


    }
    private static void payPatientBill(Scanner input, Patient[] patients){
        int id = readInt(input, "enter id ");
        Patient patient= findPatient(id, patients);
        if (patient==null){
            System.out.println("error, person with id " + id + " not found");
            return;
        }
        double amount=readDouble(input,"enter your amount ");
        if(patient.payBill(amount)){
            System.out.println("congrats, your bill remain: " + patient.getOutstandingBalance());
        }
        else{
            System.out.println("error (check amount and remain balance) ");
        }

    }
    private static void updateDoctorSpect(Scanner input, Doctor[] doctors){
        int id = readInt(input, "enter id ");
        Doctor doctor = findDoctor(id, doctors);
        if (doctor==null){
            System.out.println("error, doctor by id " + id + " not found");
            return;
        }
        System.out.println("enter new spec ");
        String spec = input.nextLine();
        String before = doctor.getSpecialization();
        doctor.setSpecialization(spec);
        if (!doctor.getSpecialization().equals(before)){
            System.out.println("congrat, u updated spec " + doctor.getSpecialization());
        }
        else{
            System.out.println("error, spec does not be null, input saved.");
        }

    }
    private static Person findPerson(int id, Patient[] patients, Doctor[] doctors){
        Patient p = findPatient(id,patients);
        if (p!=null){
            return p;
        }
        return findDoctor(id,doctors);
    }
    private static Patient findPatient(int id, Patient[] patients){
        for (Patient p: patients){
            if(p.getID()==id){
                return p;
            }
        }
        return null;
    }
    private static Doctor findDoctor(int id, Doctor[] doctors){
        for (Doctor d : doctors){
            if (d.getID()==id){
                return d;
            }
        }
        return null;
    }
    private static int readInt(Scanner input, String text){
        while (true){
            System.out.println(text);
            if (input.hasNextInt()){
                int value = input.nextInt();
                input.nextLine();
                return value;
            }
            System.out.println("error try again ");
            input.nextLine();
        }
    }
    private static double readDouble(Scanner input, String text ) {
        while (true) {
            System.out.println(text);
            if (input.hasNextDouble()) {
                double value = input.nextDouble();
                input.nextLine();
                return value;
            }
            System.out.println("error try again");
            input.nextLine();
        }
    }


}