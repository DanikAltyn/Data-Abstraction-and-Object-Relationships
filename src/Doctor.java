public class Doctor extends Person{
    private String specialization;
    private double salary;

    public Doctor(){
        super();
        this.specialization= "Not assigned";
        this.salary=0.0;
    }

    public Doctor (String name, int age, String specialization, double salary){
        super(name,age);

        this.specialization=checkdctor(specialization) ? specialization.trim() : "Not assigned";
        this.salary=ckecksalary(salary) ? salary : 0.0;
    }
    public String getSpecialization(){
        return specialization;
    }

    public void setSpecialization(String specialization) {
        if(checkdctor(specialization)) {
            this.specialization = specialization.trim();
        }
    }

    public double getSalary(){
        return salary;
    }

    public void setSalary(double salary){
        if(ckecksalary(salary)){
            this.salary=salary;
        }
    }

    @Override
    public void displayinfo(){
        System.out.println(this);
    }

    @Override
    public String toString(){
        return "Doctor ID " + getID() + ", name "+ getName() + ", age "+ getAge() + ", specialization " + specialization + ", salary " + salary;
    }

    public boolean checkdctor(String specialization){
        return specialization != null && !specialization.isBlank();
    }
    public boolean ckecksalary(double salary){
        return Double.isFinite(salary) && salary>=0.0;
    }

}

