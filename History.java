import java.time.LocalTime;
import java.time.LocalDate;

public class History {

    private LocalDate date;
    private LocalTime time;

    public History(LocalDate date, LocalTime time){
        this.date = date;
        this.time = time;
    }

    public LocalDate getDate(){
        return date;
    }

    public LocalTime getTime(){
        return time;
    }

    public void setDate(LocalDate date){
        this.date = date;
    }

    public void setTime(LocalTime time ){
        this.time = time;
    }

    @Override
    public String toString() {
        return "History [date=" + date + ", time=" + time + "]";
    }

    
    //Testing In Main Method
    
}
