import java.text.SimpleDateFormat;
import java.util.Date;
public class VariablesPractice implements VariablesPr {
    static String todayDate;
    String date;
    public static void main(String[] args) {

    }

    @Override
    public String getTodayDate() {
        SimpleDateFormat dtf = new SimpleDateFormat("yyyy-MM-dd");
        todayDate = dtf.format(new Date());   
        return todayDate;
    }

    public String getTodayDate1(String newDate){
        date = newDate;
        return date;
    }
}