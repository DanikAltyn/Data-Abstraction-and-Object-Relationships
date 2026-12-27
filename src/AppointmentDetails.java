public class AppointmentDetails {
    private final String time;
    private final String date;
    private final String room;

    public AppointmentDetails(String date, String time, String room){
        this.date=idnonblank(date) ? date.trim() : "TBD";
        this.time=idnonblank(time) ? time.trim() : "TBD";
        this.room=idnonblank(room) ? room.trim() : "not assigned";
    }
    public String getTime(){
        return time;
    }

    public String getDate() {
        return date;
    }

    public String getRoom() {
        return room;
    }

    @Override
    public String toString(){
        return "date= "+date+", time= "+time+", room= "+room;
    }

    private boolean idnonblank(String value){
        return value !=null && !value.isBlank();

    }
}
