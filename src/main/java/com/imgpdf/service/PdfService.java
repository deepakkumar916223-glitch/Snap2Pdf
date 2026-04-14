package com.imgpdf.service;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Image;

@Service
public class PdfService {
	

    public String convertImagesToPdf(List<MultipartFile> files) throws Exception {

        String fileName = System.currentTimeMillis() + ".pdf";
        String uploadDir = System.getProperty("user.dir") + "/uploads/";
        String filePath = uploadDir + fileName;

        new File(uploadDir).mkdirs();

        PdfWriter writer = new PdfWriter(filePath);
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);

        for (MultipartFile file : files) {
            ImageData data = ImageDataFactory.create(file.getBytes());
            Image img = new Image(data);
            img.setAutoScale(true);
            document.add(img);
        }

        document.close();

        return fileName;
    }
}