package com.studentperformance.studentperformance_web.controller;

import com.studentperformance.studentperformance_web.service.MLService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class PredictionController {

    private final MLService mlService;

    public PredictionController(MLService mlService) {
        this.mlService = mlService;
    }

    @PostMapping("/predict")
    public ResponseEntity<?> predict(@RequestParam("file") MultipartFile file) {

        try {
            if (file == null || file.isEmpty()) {
                return buildError("Please upload a CSV file.", HttpStatus.BAD_REQUEST);
            }

            String originalName = file.getOriginalFilename();
            if (originalName == null || !originalName.toLowerCase().endsWith(".csv")) {
                return buildError("Only CSV files are allowed.", HttpStatus.BAD_REQUEST);
            }

            File tempFile = File.createTempFile("upload-", ".csv");
            try (FileOutputStream fos = new FileOutputStream(tempFile)) {
                fos.write(file.getBytes());
            }

            Map<String, Object> response = mlService.predictFromCSV(tempFile.getAbsolutePath());
            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException e) {
            return buildError(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return buildError("Something went wrong while processing the file.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    private ResponseEntity<Map<String, Object>> buildError(String message, HttpStatus status) {
        Map<String, Object> error = new LinkedHashMap<>();
        error.put("success", false);
        error.put("message", message);
        return new ResponseEntity<>(error, status);
    }
}