package com.HealthCare.DTO;

import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.draw.LineSeparator;

public class PDFHeader {

	    public static void addHeader(
	            Document document,
	            String fromDate,
	            String toDate
	    ) throws DocumentException {

	        Font hospitalFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
	        Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 10);
	        Font reportFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);

	        // ---------------- HEADER TABLE (3 COLUMNS) ----------------
	        PdfPTable headerTable = new PdfPTable(3);
	        headerTable.setWidthPercentage(100);
	        headerTable.setWidths(new int[]{3, 4, 3});

	        // LEFT – FROM / TO DATE
	        PdfPCell left = new PdfPCell();
	        left.setBorder(Rectangle.NO_BORDER);
	        left.addElement(new Paragraph("From Date : " + fromDate, normalFont));
	        left.addElement(new Paragraph("To Date   : " + toDate, normalFont));
	        headerTable.addCell(left);

	        // CENTER – HOSPITAL NAME
	        PdfPCell center = new PdfPCell(
	                new Paragraph("HEALTHCARE MEDICAL CENTER", hospitalFont)
	        );
	        center.setBorder(Rectangle.NO_BORDER);
	        center.setHorizontalAlignment(Element.ALIGN_CENTER);
	        center.setVerticalAlignment(Element.ALIGN_MIDDLE);
	        headerTable.addCell(center);

	        // RIGHT – ADDRESS
	        PdfPCell right = new PdfPCell();
	        right.setBorder(Rectangle.NO_BORDER);
	        right.addElement(new Paragraph(
	                "No: 25, Anna Nagar\nChennai - 600040\nPhone: 044-12345678",
	                normalFont
	        ));
	        right.setHorizontalAlignment(Element.ALIGN_RIGHT);
	        headerTable.addCell(right);

	        document.add(headerTable);

	        // ---------------- LINE SEPARATOR ----------------
	        LineSeparator line = new LineSeparator();
	        line.setLineWidth(1);
	        document.add(new Chunk(line));

	        

	        document.add(new Chunk(line));
	        document.add(new Paragraph("\n"));
	    }
	
	
}
