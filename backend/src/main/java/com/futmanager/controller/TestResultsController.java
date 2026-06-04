package com.futmanager.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

@RestController
@RequestMapping("/api/test-results")
public class TestResultsController {

    @GetMapping
    public Map<String, Object> getTestResults() {
        Map<String, Object> result = new LinkedHashMap<>();
        try {
            ProcessBuilder pb = new ProcessBuilder("./mvnw", "test", "-q");
            pb.directory(new java.io.File(System.getProperty("user.dir")));
            pb.redirectErrorStream(true);
            Process process = pb.start();

            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            List<String> outputLines = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null) {
                outputLines.add(line);
            }
            int exitCode = process.waitFor();

            int testsRun = 0, failures = 0, errors = 0, skipped = 0;
            List<String> testDetails = new ArrayList<>();

            for (String l : outputLines) {
                if (l.contains("Tests run:")) {
                    // Parse surefire summary line: Tests run: X, Failures: Y, Errors: Z, Skipped: W
                    try {
                        String[] parts = l.split(",");
                        for (String part : parts) {
                            part = part.trim();
                            if (part.startsWith("Tests run:"))
                                testsRun += Integer.parseInt(part.split(":")[1].trim());
                            if (part.startsWith("Failures:"))
                                failures += Integer.parseInt(part.split(":")[1].trim());
                            if (part.startsWith("Errors:"))
                                errors += Integer.parseInt(part.split(":")[1].trim());
                            if (part.startsWith("Skipped:"))
                                skipped += Integer.parseInt(part.split(":")[1].trim());
                        }
                    } catch (Exception ignored) {
                    }
                }
                testDetails.add(l);
            }

            result.put("status", exitCode == 0 ? "PASSED" : "FAILED");
            result.put("testsRun", testsRun);
            result.put("failures", failures);
            result.put("errors", errors);
            result.put("skipped", skipped);
            result.put("passed", testsRun - failures - errors - skipped);
            result.put("output", testDetails);
        } catch (Exception e) {
            result.put("status", "ERROR");
            result.put("message", e.getMessage());
        }
        return result;
    }
}
