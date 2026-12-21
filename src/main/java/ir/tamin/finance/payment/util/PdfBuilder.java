package ir.tamin.finance.payment.util;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import java.io.ByteArrayOutputStream;
import java.util.Base64;
import java.util.Objects;

public class PdfBuilder {
    private final Document document;
    private final ByteArrayOutputStream outputStream;
    private final PdfHelper pdfHelper;

    public PdfBuilder(PdfHelper pdfHelper) {
        this.pdfHelper = pdfHelper;
        this.outputStream = new ByteArrayOutputStream();
        this.document = new Document(PageSize.A4);

        PdfWriter.getInstance(document, outputStream);
        document.open();
    }

    public PdfBuilder addHeader(Font font, String... headers) {
        for (String header : headers) {
            if (Objects.nonNull(header)) {
                document.add(pdfHelper.createText(header, font, Element.ALIGN_CENTER));
            }
        }

        return this;
    }

    public PdfBuilder addLogo(Image logo) {
        logo.setAbsolutePosition(75, 750);
        document.add(logo);

        return this;
    }

    public PdfBuilder addTable(PdfPTable table) throws DocumentException {
        document.add(table);
        return this;
    }

    public PdfBuilder addEmptyLine() throws DocumentException {
        document.add(pdfHelper.creatEmptyLine());
        return this;
    }

    public PdfBuilder addText(String text, Font font, int alignment) throws DocumentException {
        document.add(pdfHelper.createText(text, font, alignment));
        return this;
    }

    public String build() {
        document.close();
        return Base64.getEncoder().encodeToString(outputStream.toByteArray());
    }

    public byte[] buildAsByteArray() {
        document.close();
        return outputStream.toByteArray();
    }


}