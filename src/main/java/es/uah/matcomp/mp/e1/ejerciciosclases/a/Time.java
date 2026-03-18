package es.uah.matcomp.mp.e1.ejerciciosclases.a;

public class Time {
    private int hour;
    private int minute;
    private int second;

    public Time(int hour, int minute, int second) {
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    public int getHour() {
        return hour;
    }

    public int getMinute() {
        return minute;
    }

    public int getSecond() {
        return second;
    }

    public void setHour(int hour) {
        this.hour = hour;
    }

    public void setMinute(int minute) {
        this.minute = minute;
    }

    public void setSecond(int second) {
        this.second = second;
    }

    public void setTime(int hour, int minute, int second) {
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    public String toString() {
        String strSecond = Integer.toString(second);
        String strMinute = Integer.toString(minute);
        String strHour = Integer.toString(hour);
        if (second<10) {
            strSecond = "0" + strSecond;
        }
        if (minute<10) {
            strMinute = "0" + strMinute;
        }
        if (hour<10) {
            strHour = "0" + strHour;
        }
        return strHour + ":" + strMinute + ":" + strSecond;
    }

    public Time nextSecond() {
        second+=1;
        if (second==60) {
            second=0;
            minute+=1;
        }
        if(minute==60) {
            minute=0;
            hour+=1;
        }
        if(hour==24) {
            hour=0;
        }

        return this; //Devuelvo this
    }

    public Time previousSecond() {
        second-=1;
        if (second<0) {
            second+=60;
            minute-=1;
        }
        if(minute<0) {
            minute+=60;
            hour-=1;
        }
        if(hour<0) {
            hour+=24;
        }
        return this;
    }
}
