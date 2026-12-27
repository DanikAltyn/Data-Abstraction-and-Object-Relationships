public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;
    public Patient(){
        super();
        this.diagnosis="Not assigned";
        this.outstandingBalance=0.0;
    }
    public Patient (String name, int age, String diagnosis, double outstandingBalance){
        super(name,age);
        this.diagnosis=checkdiagnosis(diagnosis) ? diagnosis.trim() : "Not assigned";
        this.outstandingBalance=checkoutstandintbalance(outstandingBalance) ? outstandingBalance : 0.0;
    }
    public String getDiagnosis(){
        return diagnosis;
    }
    public void setDiagnosis(String diagnosis){
        if (checkdiagnosis(diagnosis)){
            this.diagnosis=diagnosis.trim();
        }
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }
    @Override
    public boolean addCharge(double amount){
        if (!Double.isFinite(amount) || amount<=0){
            return false;
        }
        if (!ispositive(outstandingBalance) || outstandingBalance<0){
            return false;
        }
        double updated = this.outstandingBalance+amount;
        if (!Double.isFinite(updated)){
            return false;
        }
        if(!checkoutstandintbalance(updated)){
            return false;
        }
        this.outstandingBalance=updated;
        return true;
    }
    @Override
    public boolean payBill(double amount){
        if (!Double.isFinite(amount) || amount<=0){
            return false;
        }
        if (!ispositive(outstandingBalance) || amount>this.outstandingBalance || outstandingBalance < 0){
            return false;
        }
        double updated =this.outstandingBalance-amount;
        if (!Double.isFinite(updated)){
            return false;
        }
        this.outstandingBalance=updated;
        return true;
    }
    @Override
    public void displayinfo(){
        System.out.println(this);
    }

    @Override
    public String toString(){
        return "Patient ID " + getID() + ", name "+ getName() + ", age "+ getAge() + ", diagnosis " + diagnosis+ ", outstandingBalance " + outstandingBalance;
    }

    public boolean checkdiagnosis(String diagnosis){
        return diagnosis != null && !diagnosis.isBlank();
    }
    public boolean checkoutstandintbalance(double outstandingBalance){
        return Double.isFinite(outstandingBalance) && outstandingBalance>=0.0;
    }
    public boolean ispositive(double outstandingBalance){
        return Double.isFinite(outstandingBalance) && outstandingBalance>0.0;
    }

}
