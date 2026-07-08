package com.glowrise.documentservice.service;

import com.glowrise.documentservice.record.PageText;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class DocumentExtractionService {
    public List<PageText> extractPDFChunk(MultipartFile doc) {
        List<PageText> pages = new ArrayList<>();

        try (PDDocument document = Loader.loadPDF(doc.getBytes())) {
            PDFTextStripper stripper = new PDFTextStripper();
            int totalPages = document.getNumberOfPages();

            for (int page = 1; page <= totalPages; page++) {
                stripper.setStartPage(page);
                stripper.setEndPage(page);
                String text = stripper.getText(document);
                pages.add(new PageText(page, text));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return pages;
    }
}
