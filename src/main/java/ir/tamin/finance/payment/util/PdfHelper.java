package ir.tamin.finance.payment.util;

import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.Image;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import ir.tamin.finance.payment.exception.BusinessException;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class PdfHelper {
    public Font loadFont(String path, float size) {
        BaseFont baseFont;
        try {
            baseFont = BaseFont.createFont(path, BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
        } catch (IOException e) {
            throw new BusinessException("font.path.not.found");
        }
        return new Font(baseFont, size);
    }

    public Image loadImage(String path, float fitWidth, float fitHeight)  {
        Image image;
        try {
            image = Image.getInstance(new ClassPathResource(path).getContentAsByteArray());
        } catch (IOException e) {
            throw new BusinessException("image.path.not.found");
        }
        image.scaleToFit(fitWidth, fitHeight);
        return image;
    }

    public PdfPTable createText(String text, Font font, int alignment) {
        return createSingleCellTable(text, font, alignment, Rectangle.NO_BORDER);
    }

    public Paragraph creatEmptyLine() {
        return new Paragraph(" ");
    }

    public PdfPTable createTable(float[] columnWidths) {
        PdfPTable table = new PdfPTable(columnWidths.length);
        table.setWidthPercentage(100);
        table.setRunDirection(PdfWriter.RUN_DIRECTION_RTL);
        table.setWidths(columnWidths);
        return table;
    }

    public void addRowTable(PdfPTable table, Font font, float padding, String... values) {
        for (String value : values) {
            table.addCell(createCell(value, font, padding));
        }
    }

    public void addHeaderRowTable(PdfPTable table, Font font, float padding, String... headers) {
        for (String header : headers) {
            table.addCell(createCell(header, font, padding));
        }
        table.setHeaderRows(1);
    }

    public PdfPCell createCell(String text, Font font, float padding) {
        PdfPCell cell = baseCell(text, font, padding);
        cell.setBorderWidth(1f);
        return cell;
    }

    public PdfPCell createCell(String text, Font font, float padding, int colspan) {
        PdfPCell cell = baseCell(text, font, padding);
        cell.setBorderWidth(1f);
        cell.setColspan(colspan);
        return cell;
    }

    private PdfPTable createSingleCellTable(String text, Font font, int alignment, int border) {
        PdfPCell cell = baseCell(text, font, 5f);
        cell.setHorizontalAlignment(alignment);
        cell.setBorder(border);

        PdfPTable table = new PdfPTable(1);
        table.setWidthPercentage(100);
        table.setRunDirection(PdfWriter.RUN_DIRECTION_RTL);
        table.addCell(cell);

        return table;
    }

    private PdfPCell baseCell(String text, Font font, float padding) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setRunDirection(PdfWriter.RUN_DIRECTION_RTL);
        cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setPadding(padding);
        return cell;
    }
}