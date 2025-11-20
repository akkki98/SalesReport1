package com.example.salesreportapi.service;

import com.example.salesreportapi.model.SalesReport;
import com.example.salesreportapi.repository.SalesReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SalesReportService {

    private final SalesReportRepository salesReportRepository;

    @Autowired
    public SalesReportService(SalesReportRepository salesReportRepository) {
        this.salesReportRepository = salesReportRepository;
    }

    public List<SalesReport> findAll() {
        return salesReportRepository.findAll();
    }

    public Optional<SalesReport> findById(Long id) {
        return salesReportRepository.findById(id);
    }

    public SalesReport save(SalesReport salesReport) {
        return salesReportRepository.save(salesReport);
    }

    public void deleteById(Long id) {
        salesReportRepository.deleteById(id);
    }
}