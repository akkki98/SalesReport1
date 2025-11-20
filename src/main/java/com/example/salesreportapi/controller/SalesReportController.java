package com.example.salesreportapi.controller;

import com.example.salesreportapi.model.SalesReport;
import com.example.salesreportapi.service.SalesReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sales-reports")
public class SalesReportController {

    private final SalesReportService salesReportService;

    @Autowired
    public SalesReportController(SalesReportService salesReportService) {
        this.salesReportService = salesReportService;
    }

    @GetMapping
    public ResponseEntity<List<SalesReport>> getAllSalesReports() {
        List<SalesReport> reports = salesReportService.getAllSalesReports();
        return new ResponseEntity<>(reports, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalesReport> getSalesReportById(@PathVariable Long id) {
        SalesReport report = salesReportService.getSalesReportById(id);
        return report != null ? new ResponseEntity<>(report, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<SalesReport> createSalesReport(@RequestBody SalesReport salesReport) {
        SalesReport createdReport = salesReportService.createSalesReport(salesReport);
        return new ResponseEntity<>(createdReport, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SalesReport> updateSalesReport(@PathVariable Long id, @RequestBody SalesReport salesReport) {
        SalesReport updatedReport = salesReportService.updateSalesReport(id, salesReport);
        return updatedReport != null ? new ResponseEntity<>(updatedReport, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSalesReport(@PathVariable Long id) {
        boolean isDeleted = salesReportService.deleteSalesReport(id);
        return isDeleted ? new ResponseEntity<>(HttpStatus.NO_CONTENT) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}