package lab2.contacts;

import java.util.Date;

public abstract class Contact {
    private String date;

    public Contact() {
    }

    public Contact(String date) {
        this.date = date;
    }
    public boolean isNewerThan(Contact c){
        return date.compareTo(c.date)>0;
    }
    public abstract String getType();

}
