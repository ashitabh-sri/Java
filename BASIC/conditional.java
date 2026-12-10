package JAVA.NOTES;

public class conditional {
    public static void main(String[] args) {
        int doy = 2005;
        if (doy <= 1996) {
            System.out.println("Gen X - Millenial");
        } else if (doy > 1996 && doy <= 2012) {
            System.out.println("Gen Z - Zoomers");
        } else {
            System.out.println("Gen Alpha");
        }

        int day = 5;
        String dname;
        // takes input as integer or char only
        switch (day) {
            case 1:
                dname = "Monday";
                break;
            case 2:
                dname = "Tuesday";
                break;
            case 3:
                dname = "Wednesday";
                break;
            case 4:
                dname = "Thursday";
                break;
            case 5:
                dname = "Friday";
                break;
            case 6:
                dname = "Saturday";
                break;
            case 7:
                dname = "Sunday";
                break;
            default: // if none of cases match
                dname = "Invalid Day!";
                break;
        }
        System.out.println(dname);

        int a = 7;
        String num = (a % 2 == 0) ? "Even" : "Odd"; // Ternary Operator
        System.out.println(num);
    }
}