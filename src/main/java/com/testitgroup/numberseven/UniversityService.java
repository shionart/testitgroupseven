package com.testitgroup.numberseven;

import lombok.extern.slf4j.Slf4j;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;

import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
@Slf4j
public class UniversityService {

    private static final String API_URL = "http://universities.hipolabs.com/search?country=Indonesia";
    private static final String CSV_FILE_PATH = "universities_indonesia.csv";

    /**
     * Main function to fetch university data from the API, process it, and save as CSV.
     */
    public void fetchAndSaveAsCsv() {
        RestTemplate restTemplate = new RestTemplate();
        log.info("Starting the process to fetch university data and save as CSV...");
        log.info("Fetching data from: " + API_URL);
        UniversityDTO[] universities = restTemplate.getForObject(API_URL, UniversityDTO[].class);

        if (universities == null || universities.length == 0) {
            log.warn("No data found or failed to fetch from the API.");
            return;
        }

        Map<String, UniversityDTO> validUniqueUniversities = this.deduplicateAndValidate(universities);
        log.info("Found " + validUniqueUniversities.size() + " unique, valid records. Writing to CSV...");
        this.writeToCsv(validUniqueUniversities);
    }

    /**
     * Deduplicates and validates the university data.
     * Key: Normalized University Name, Value: DTO 
     * @param universities
     * @return
     */
    private Map<String, UniversityDTO> deduplicateAndValidate(UniversityDTO[] universities) {
        Map<String, UniversityDTO> validUniqueUniversities = new LinkedHashMap<>();

        for (UniversityDTO uni : universities) {
            if (!StringUtils.hasText(uni.getName()) || !StringUtils.hasText(uni.getCountry())) {
                continue; 
            }
            String uniqueKey = uni.getName().trim().toLowerCase();
            validUniqueUniversities.computeIfAbsent(uniqueKey, k -> uni);
        }

        return validUniqueUniversities;
    }

    /**
     * Writes the valid and unique university data to a CSV file using Apache Commons CSV.
     * @param universities
     */
    private void writeToCsv(Map<String, UniversityDTO> universities) {
        try (FileWriter out = new FileWriter(CSV_FILE_PATH);
             CSVPrinter printer = new CSVPrinter(out, CSVFormat.DEFAULT.builder()
                     .setHeader("name", "country", "alpha_two_code", "state_province", "domains", "web_pages")
                     .build())) {

            for (UniversityDTO uni : universities.values()) {
                this.writeCsvRecord(printer, uni);
            }
            log.info("Process Completed! File saved as: " + CSV_FILE_PATH);
            
        } catch (IOException e) {
            log.error("Failed to write to CSV: " + e.getMessage());
        }
    }

    /**
     * Helper method to write a single university record to the CSV, 
     * handling nulls and formatting lists as semicolon-separated strings.
     * @param printer
     * @param uni
     * @throws IOException
     */
    private void writeCsvRecord(CSVPrinter printer, UniversityDTO uni) throws IOException {
        String stateProvince = uni.getStateProvince() != null ? uni.getStateProvince() : "";
        String domains = uni.getDomains() != null ? String.join(";", uni.getDomains()) : "";
        String webPages = uni.getWebPages() != null ? String.join(";", uni.getWebPages()) : "";
        String alphaTwoCode = uni.getAlphaTwoCode() != null ? uni.getAlphaTwoCode() : "";

        printer.printRecord(
                uni.getName(),
                uni.getCountry(),
                alphaTwoCode,
                stateProvince,
                domains,
                webPages
        );
    }
}