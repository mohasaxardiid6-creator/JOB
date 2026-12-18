package JOB;

import java.awt.print.PrinterJob;

public class PrintJob {

    String jobID;
    String studentName;
    String documentName;
    int pages;

    PrintJob(String jobID, String studentName,
             String documentName, int pages) {

        this.jobID = jobID;
        this.studentName = studentName;
        this.documentName = documentName;
        this.pages = pages;
    }

    public String toString() {

        return jobID + " | " + studentName
                + " | " + documentName
                + " | " + pages + " pages";
    }
}