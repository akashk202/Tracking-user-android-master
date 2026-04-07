package com.vehiclest.grse.utils;

import android.util.Log;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;



public class DayTime {
    private static DayTime ourInstance = new DayTime();
    public String DATE_FORMATE = "hh:mm aa";

    private DayTime() {
    }

    public static DayTime getInstance() {
        return ourInstance;
    }

    public String getDateTime() {
        SimpleDateFormat dateFormat = new SimpleDateFormat(
                DATE_FORMATE, Locale.getDefault());
        Date date = new Date();
        return dateFormat.format(date);
    }

    public String getTimeFor(String dateFormat) {
        SimpleDateFormat formateddate = new SimpleDateFormat(
                dateFormat, Locale.getDefault());
        Date date = new Date();
        return formateddate.format(date);
    }

    public String getReadableTime(String time) {
        try {
            String _24HourTime = time;
            SimpleDateFormat _24HourSDF = new SimpleDateFormat("HH:mm");
            SimpleDateFormat _12HourSDF = new SimpleDateFormat("hh:mm a");
            Date _24HourDt = _24HourSDF.parse(_24HourTime);
            return _12HourSDF.format(_24HourDt);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return time;
    }

    public long getTime() {
        Date current = parseDate(getDateTime());
        return current.getTime();
    }
//    public String getDateReadable() {
//        SimpleDateFormat dateFormat = new SimpleDateFormat(
//                AppConstant.DATE_FORMATE_READABLE, Locale.getDefault());
//        Date date = new Date();
//        return dateFormat.format(date);
//    }

    public Date parseDate(String stringDate) {
        SimpleDateFormat dateFormat = new SimpleDateFormat(
                DATE_FORMATE, Locale.getDefault());
        try {
            Date date = dateFormat.parse(stringDate);
            return date;
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return null;
    }

    public long minuteDifferenceFromNow(String dateToCheck) {

        long diffInMin = 0;
        try {
            Date current = parseDate(getDateTime());
            Date lasttapped = parseDate(dateToCheck);
            long different = lasttapped.getTime() - current.getTime();
            diffInMin = TimeUnit.MILLISECONDS.toMinutes(different);
            Log.d("Current Date...", "" + current);
            Log.d("Last tap Date...", "" + lasttapped);
            Log.d("Differernce Date...", "" + diffInMin);
            if (diffInMin <= 0) {
                return -1;
            }
        } catch (Exception e) {
            return 0;
        }
        return diffInMin;
    }

    public boolean checkCurrentBetween(String startTime, String endTime) {
        Date current = parseDate(getDateTime());//
        Date start = parseDate(startTime);
        Date end = parseDate(endTime);
        Log.d("Current Date...", "" + current);
        Log.d("Start Date...", "" + start);
        Log.d("end Date...", "" + end);
        long startHourMilli = start.getTime();
        long endHourMilli = end.getTime();
        long currentMilli = current.getTime();

        if (endHourMilli > startHourMilli) {
            if (currentMilli >= startHourMilli && currentMilli <= endHourMilli) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public String syncTimeDiiferenceFrom(String dateToCheck) {

        try {
            Date current = parseDate(getDateTime());
            Date lasttapped = parseDate(dateToCheck);
            long different = current.getTime() - lasttapped.getTime();
            long diffInMin = TimeUnit.MILLISECONDS.toMinutes(different);
            long diffInHr = TimeUnit.MILLISECONDS.toHours(different);
            long diffInDay = TimeUnit.MILLISECONDS.toDays(different);
            Log.d("Current Date...", "" + current);
            Log.d("Last tap Date...", "" + lasttapped);
            Log.d("Differernce Date...", "" + diffInMin);
            if (diffInDay > 0) {
                return diffInDay + ((diffInDay > 1) ? " Days" : " Day") + " ago";
            } else if (diffInHr > 0) {
                return diffInHr + " hr ago";
            } else if (diffInMin > 0) {
                return diffInMin + " min ago";
            }

        } catch (Exception e) {
            return "";
        }
        return "just now";
    }

    public boolean getWeakEnds() {

        try {
            Calendar calendar = Calendar.getInstance();
            int day = calendar.get(Calendar.DAY_OF_WEEK);

            if (day == Calendar.SUNDAY || day == Calendar.SATURDAY) {
                return true;
            }

        } catch (Exception e) {
            return false;
        }
        return false;
    }
}