package com.superx.Controller;

import com.superx.Model.Report;
import java.util.ArrayList;
import java.util.List;

public class ReportManager {
    private static List<Report> reports = new ArrayList<>();

    public static void addReport(Report report) {
        reports.add(report);
    }
    
    public static List<Report> getAllReports() {
        return new ArrayList<>(reports);
    }
}