public class ResultCalculator {

    public static int total(int s1, int s2, int s3) {
        return s1 + s2 + s3;
    }

    public static double percentage(int total) {
        int maxMarks = 300;
        double percent = (total * 100.0) / maxMarks;
        return Math.round(percent * 100.0) / 100.0;   
    }

    public static double cgpa(double percentage) {
        double cgpa = percentage / 10.0;
        return Math.round(cgpa * 100.0) / 100.0;  
    }

    public static String grade(double percentage) {

        if (percentage >= 90) return "A";
        else if (percentage >= 75) return "B";
        else if (percentage >= 60) return "C";
        else if (percentage >= 50) return "D";
        else return "F";
    }
}