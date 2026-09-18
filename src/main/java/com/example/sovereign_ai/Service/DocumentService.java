
package com.example.sovereign_ai.Service;

import com.example.sovereign_ai.entity.Document;
import com.example.sovereign_ai.repository.DocumentRepository;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class DocumentService {

    private final DocumentRepository documentRepository;

    public DocumentService(
            DocumentRepository documentRepository) {

        this.documentRepository =
                documentRepository;
    }

    public Document uploadPdf(
            MultipartFile file) throws Exception {

        // Check file
        if (file.isEmpty()) {
            throw new IllegalArgumentException(
                    "File is empty"
            );
        }

        // Check PDF
        if (!"application/pdf".equals(
                file.getContentType())) {

            throw new IllegalArgumentException(
                    "Only PDF files are allowed"
            );
        }

        // Convert uploaded file to bytes
        byte[] pdfBytes =
                file.getBytes();

        String extractedText;

        // Load PDF
        try (PDDocument pdfDocument =
                     Loader.loadPDF(pdfBytes)) {

            // Extract text
            PDFTextStripper stripper =
                    new PDFTextStripper();

            extractedText =
                    stripper.getText(pdfDocument);
        }

        // Save document information
        Document document =
                new Document();

        document.setFileName(
                file.getOriginalFilename()
        );

        document.setContentType(
                file.getContentType()
        );

        document.setExtractedText(
                extractedText
        );

        return documentRepository.save(
                document
        );
    }
}