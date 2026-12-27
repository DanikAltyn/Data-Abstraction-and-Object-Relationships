public class Department {
    private String name;
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors){
        if(name!=null && !name.isBlank()){
            this.name=name.trim();
        }
        else{
            this.name="General Department";
        }

        if(doctors!=null){
            this.doctors=doctors;
        }
        else{
            this.doctors= new Doctor[0];
        }
    }
    public String getName(){
        return name;
    }

    public Doctor[] getDoctors() {
        return doctors;
    }
    boolean containtDoctorByID(int doctorID){
        for(int i=0; i<doctors.length; i++){
            if (doctors[i] != null && doctors[i].getID()==doctorID){
                return true;
            }
        }
        return false;
    }

    public void displayinfo(){
        System.out.println(this);
    }

    @Override
    public String toString(){
        String result= "Department name= "+name+", doctors= ";
        for(int i=0; i< doctors.length; i++){
            result+=doctors[i].getName()+"ID= "+doctors[i].getID();
            if (i<doctors.length-1){
                result+= ", ";
            }
        }
        return result;
    }

}
