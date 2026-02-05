package com.synapx.service;

import com.synapx.model.ClaimData;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Files;

@Service
public class TextExtractorService {

    // Step 1 → extract raw text
    public String extractText(File file) throws Exception {

        if (file.getName().toLowerCase().endsWith(".pdf")) {
            try (PDDocument document = PDDocument.load(file)) {
                PDFTextStripper stripper = new PDFTextStripper();
                return stripper.getText(document);
            }
        }

        return Files.readString(file.toPath());
    }


    // Step 2 → parse text → ClaimData
    public ClaimData parse(String text) {

        ClaimData data = new ClaimData();

        if (text == null || text.isBlank()) {
            return data;
        }

        for (String line : text.split("\\r?\\n")) {

            String[] parts = line.split(":", 2);
            if (parts.length < 2) continue;

            String key = parts[0].trim().toLowerCase();
            String value = parts[1].trim();

            switch (key) {

                case "policy number":
                    data.setPolicyNumber(value);
                    break;

                case "policyholder name":
                    data.setPolicyholderName(value);
                    break;

                case "claim type":
                    data.setClaimType(value.toLowerCase());
                    break;

                case "estimated damage":
                    value = value.replaceAll("[^0-9.]", "");
                    data.setEstimatedDamage(Double.parseDouble(value));
                    break;

                case "description":
                    data.setDescription(value);
                    break;
            }
        }

        return data;
    }
}
