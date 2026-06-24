package com.HealthCare.service.impl;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.HealthCare.repository.DentalProcedureRepository;
import com.HealthCare.service.ConsentPdfService;
import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

@Service
public class ConsentPdfServiceImpl implements ConsentPdfService {

    private static final Color BLUE = new Color(0, 45, 100);
    private static final Color LIGHT_BLUE = new Color(244, 247, 252);
    private static final Color BORDER = new Color(185, 190, 198);

    @Autowired
    private DentalProcedureRepository consentRepository;

    @Override
    public byte[] generateConsentPdf(int procedureRecordId) {
        Map<String, Object> data = consentRepository.getConsentDetails(procedureRecordId);
        if (data == null || data.isEmpty()) {
            throw new IllegalArgumentException("Consent details not found");
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {
            Document doc = new Document(PageSize.A4, 52, 52, 48, 44);
            PdfWriter.getInstance(doc, out);
            doc.open();

            Font title   = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 15, BLUE);
            Font header  = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, BLUE);
            Font bold    = FontFactory.getFont(FontFactory.HELVETICA_BOLD,  9, Color.BLACK);
            Font regular = FontFactory.getFont(FontFactory.HELVETICA,       9, Color.BLACK);
            Font small   = FontFactory.getFont(FontFactory.HELVETICA,       8, Color.DARK_GRAY);

            String today = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MMM-yyyy"));

            // ── PAGE 1 ──────────────────────────────────────────────────────────
            addHospitalHeader(doc, data, title, small);

            Paragraph formTitle = new Paragraph("DENTAL TREATMENT CONSENT FORM", header);
            formTitle.setAlignment(Element.ALIGN_CENTER);
            formTitle.setSpacingBefore(10);
            formTitle.setSpacingAfter(12);
            doc.add(formTitle);

            addSectionTitle(doc, "PATIENT INFORMATION", header);
            addInfoTable(doc, regular, bold, new String[][] {
                    {"Patient Name",      value(data, "patient_name")},
                    {"Patient ID",        value(data, "patient_id")},
                    {"Date of Birth",     value(data, "patient_dob")},
                    {"Gender",            value(data, "patient_gender")},
                    {"Address",           value(data, "patient_address")},
                    {"Mobile Number",     value(data, "patient_mobile")},
                    {"Email ID",          value(data, "patient_email")},
                    {"Emergency Contact", value(data, "emergency_contact")},
                    {"Date",              today},
            });

            addSectionTitle(doc, "TREATMENT DETAILS", header);
            String doctor = value(data, "doctor_name");
            String qualification = value(data, "doctor_qualification");
            if (!qualification.isEmpty()) {
                doctor = doctor + " (" + qualification + ")";
            }
            addInfoTable(doc, regular, bold, new String[][] {
                    {"Consulting Dentist",      doctor},
                    {"Diagnosis",               value(data, "diagnosis")},
                    {"Recommended Treatment",   value(data, "procedure_name")},
                    {"Tooth Number(s)",         value(data, "tooth_numbers")},
            });

            addSectionTitle(doc, "PATIENT CONSENT DECLARATION", header);
            // Patient name: BOLD + UNDERLINED + UPPERCASE
            addConsentText(doc, value(data, "patient_name"), regular, bold);

            // ── PAGE 2 ──────────────────────────────────────────────────────────
            doc.newPage();

            addSectionTitle(doc, "SPECIAL INSTRUCTIONS / ADDITIONAL NOTES", header);
            addNotesBox(doc, regular);

            addSectionTitle(doc, "SIGNATURE SECTION", header);
            addSignatureTable(doc, regular, bold, today);

            addSectionTitle(doc, "FOR CLINIC USE ONLY", header);
            addInfoTable(doc, regular, bold, new String[][] {
                    {"Consent Form Verified By", "-"},
                    {"Registration Number",      value(data, "doctor_registration")},
                    {"Remarks",                  "-"},
            });

            Paragraph footer = new Paragraph(
                    "This document is confidential and forms part of the patient's dental records at "
                            + value(data, "hospital_name") + ". Generated on " + today + ".", small);
            footer.setAlignment(Element.ALIGN_CENTER);
            footer.setSpacingBefore(12);
            doc.add(footer);

            doc.close();
        } catch (Exception e) {
            System.out.println("Exception at consent form download: " + e.getMessage());
        }
        return out.toByteArray();
    }

    // ── Helpers ─────────────────────────────────────────────────────────────────

    private void addHospitalHeader(Document doc, Map<String, Object> data, Font title, Font small) {
        try {
            String hospitalName = value(data, "hospital_name").toUpperCase(Locale.ROOT);
            Paragraph name = new Paragraph(hospitalName, title);
            name.setAlignment(Element.ALIGN_CENTER);
            doc.add(name);

            Paragraph details = new Paragraph(
                    value(data, "hospital_address") + "\nTel: " + value(data, "hospital_phone")
                            + " | Email: " + value(data, "hospital_email"), small);
            details.setAlignment(Element.ALIGN_CENTER);
            details.setSpacingAfter(8);
            doc.add(details);

            PdfPTable line = new PdfPTable(1);
            line.setWidthPercentage(100);
            PdfPCell cell = new PdfPCell(new Phrase(""));
            cell.setBorder(Rectangle.BOTTOM);
            cell.setBorderColor(BLUE);
            cell.setBorderWidth(1.4f);
            cell.setFixedHeight(2f);
            line.addCell(cell);
            doc.add(line);
        } catch (Exception e) {
            // handle exception
        }
    }

    private void addSectionTitle(Document doc, String text, Font font) {
        Paragraph paragraph = new Paragraph(text, font);
        paragraph.setSpacingBefore(10);
        paragraph.setSpacingAfter(3);
        doc.add(paragraph);

        PdfPTable line = new PdfPTable(1);
        line.setWidthPercentage(100);
        PdfPCell cell = new PdfPCell(new Phrase(""));
        cell.setBorder(Rectangle.BOTTOM);
        cell.setBorderColor(BLUE);
        cell.setBorderWidth(0.8f);
        cell.setFixedHeight(2f);
        line.addCell(cell);
        doc.add(line);
    }

    private void addInfoTable(Document doc, Font regular, Font bold, String[][] rows) {
        PdfPTable table = new PdfPTable(2);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{32, 68});
        table.setSpacingBefore(4);
        table.setSpacingAfter(4);
        for (String[] row : rows) {
            addCell(table, row[0] + ":", bold, LIGHT_BLUE);
            addCell(table, row[1], regular, Color.WHITE);
        }
        doc.add(table);
    }

    private void addConsentText(Document doc, String patientName, Font regular, Font bold) {
        Phrase phrase = new Phrase();
        phrase.add(new Chunk("I, ", regular));

        // ✅ UPPERCASE + BOLD + UNDERLINED
        Chunk nameChunk = new Chunk(patientName.toUpperCase(Locale.ROOT), bold);
        nameChunk.setUnderline(0.8f, -2.0f);
        phrase.add(nameChunk);

        phrase.add(new Chunk(", hereby confirm that:", regular));

        Paragraph intro = new Paragraph();
        intro.add(phrase);
        intro.setSpacingBefore(4);
        intro.setSpacingAfter(4);
        doc.add(intro);

        String[] points = new String[]{
                "I have been informed about my dental condition and the recommended treatment/procedure.",
                "The dentist has explained the nature of the treatment, expected benefits, possible risks, complications, and alternative treatment options.",
                "I understand that no guarantee has been made regarding the success of the treatment.",
                "I understand that some procedures may require multiple visits and follow-up appointments.",
                "I understand the possible risks involved, including pain, discomfort, swelling, infection, bleeding, sensitivity, failure of treatment, need for additional procedures, and allergic reaction to medicines or anesthesia.",
                "I confirm that I have disclosed my complete medical history, including allergies, medications, diabetes, blood pressure, heart conditions, pregnancy status, or any other health issues.",
                "I authorize the dentist and dental staff to perform the necessary treatment/procedure and administer local anesthesia, medicines, and required dental procedures.",
                "I understand the treatment cost and payment terms explained to me.",
                "I consent to diagnostic procedures such as X-rays, scans, photographs, and records required for treatment.",
                "I understand that treatment records may be maintained confidentially as per clinic policy."
        };
        for (int i = 0; i < points.length; i++) {
            String number = (i + 1) + ".";
            Paragraph point = new Paragraph();
            point.setIndentationLeft(22);
            point.setFirstLineIndent(-22);
            point.setSpacingAfter(3);
            point.add(new Chunk(number + "   ", regular));
            point.add(new Chunk(points[i], regular));
            doc.add(point);
        }
    }

    private void addNotesBox(Document doc, Font regular) {
        PdfPTable table = new PdfPTable(2);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{20, 80});
        table.setSpacingBefore(6);
        PdfPCell label = new PdfPCell(new Phrase("Notes:", regular));
        label.setBorder(Rectangle.NO_BORDER);
        table.addCell(label);
        PdfPCell box = new PdfPCell(new Phrase(" "));
        box.setFixedHeight(46);
        box.setBorderColor(BORDER);
        table.addCell(box);
        doc.add(table);
    }

    private void addSignatureTable(Document doc, Font regular, Font bold, String today) {
        PdfPTable table = new PdfPTable(3);
        table.setWidthPercentage(100);
        table.setSpacingBefore(8);
        String[] headers = {"Patient / Guardian", "Dentist", "Witness (Optional)"};
        for (String h : headers) {
            PdfPCell cell = new PdfPCell();
            cell.setBackgroundColor(LIGHT_BLUE);
            cell.setBorderColor(BORDER);
            cell.addElement(new Paragraph(h, bold));
            cell.addElement(new Paragraph("Signature:", regular));
            cell.addElement(new Paragraph("\n____________________", regular));
            cell.addElement(new Paragraph("Date: " + today, regular));
            table.addCell(cell);
        }
        doc.add(table);
    }

    private void addCell(PdfPTable table, String text, Font font, Color background) {
        PdfPCell cell = new PdfPCell(new Phrase(text == null ? "" : text, font));
        cell.setPadding(5);
        cell.setBorderColor(BORDER);
        cell.setBackgroundColor(background);
        table.addCell(cell);
    }

    private String value(Map<String, Object> data, String key) {
        Object val = data.get(key);
        return val == null ? "" : val.toString();
    }
}
