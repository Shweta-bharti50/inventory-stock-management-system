package com.jsp.stock.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itextpdf.text.Document;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.jsp.stock.Entity.Sales;
import com.jsp.stock.Repository.SalesRepository;

import jakarta.servlet.http.HttpServletResponse;

@Service
public class InvoiceService {

	@Autowired
	private SalesRepository salesRepo;

	public void generateInvoice(Long saleId, HttpServletResponse response) throws Exception {

		Optional<Sales> optionalSale = salesRepo.findById(saleId);

		if (optionalSale.isEmpty()) {
			throw new RuntimeException("Sale not found");
		}

		Sales sale = optionalSale.get();

		response.setContentType("application/pdf");
		response.setHeader("Content-Disposition", "attachment; filename=invoice.pdf");

		Document document = new Document();
		PdfWriter.getInstance(document, response.getOutputStream());

		document.open();

		Font fontTitle = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
		Paragraph title = new Paragraph("INVOICE", fontTitle);
		title.setAlignment(Paragraph.ALIGN_CENTER);
		document.add(title);

		document.add(new Paragraph(" ")); // space

		// Details
		document.add(new Paragraph("Product: " + sale.getProduct().getName()));
		document.add(new Paragraph("Quantity: " + sale.getQuantity()));
		document.add(new Paragraph("Price: " + sale.getSellingPrice()));

		double total = sale.getQuantity() * sale.getSellingPrice();
		document.add(new Paragraph("Total Amount: " + total));

		document.add(new Paragraph("Date: " + sale.getDate()));

		document.add(new Paragraph(" "));
		document.add(new Paragraph("Thank you for your purchase!"));

		document.close();
	}
}
