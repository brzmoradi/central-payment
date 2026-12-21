package ir.tamin.finance.payment.service.report;

import com.lowagie.text.Font;
import com.lowagie.text.Image;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import ir.tamin.finance.payment.dto.payment.PaymentGroupDetailCalculateBranchReportDTO;
import ir.tamin.finance.payment.dto.payment.PaymentGroupDetailCalculateProvinceReportDTO;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.util.PdfBuilder;
import ir.tamin.finance.payment.util.PdfHelper;
import ir.tamin.finance.payment.util.PersianDateUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

import static ir.tamin.finance.payment.constant.PdfConstants.AMOUNT;
import static ir.tamin.finance.payment.constant.PdfConstants.AMOUNT_TOTAL;
import static ir.tamin.finance.payment.constant.PdfConstants.BRANCH_NAME;
import static ir.tamin.finance.payment.constant.PdfConstants.B_NAZANIN_FONT_PATH;
import static ir.tamin.finance.payment.constant.PdfConstants.CODE;
import static ir.tamin.finance.payment.constant.PdfConstants.COUNT;
import static ir.tamin.finance.payment.constant.PdfConstants.FONT_SIZE_10;
import static ir.tamin.finance.payment.constant.PdfConstants.PROVINCE_NAME;
import static ir.tamin.finance.payment.constant.PdfConstants.ROW;
import static ir.tamin.finance.payment.constant.PdfConstants.TAMIN_LOGO_PATH;
import static ir.tamin.finance.payment.constant.PdfConstants.TAMIN_REPORT_TITTLE;

@Service
@RequiredArgsConstructor
public class PaymentGroupDetailReportProvinceAndBranchPdfServiceImpl implements PaymentGroupDetailReportProvinceAndBranchPdfService {

    private final PdfHelper pdfHelper;

    @Override
    public String PaymentGroupDetailByProvince(List<PaymentGroupDetailCalculateProvinceReportDTO> list, PaymentGroupResult paymentGroupResult) throws Exception {
        Font font = pdfHelper.loadFont(B_NAZANIN_FONT_PATH, FONT_SIZE_10);
        Image logo = pdfHelper.loadImage(TAMIN_LOGO_PATH, 50, 50);
        PdfBuilder pdfBuilder = new PdfBuilder(pdfHelper);

        return pdfBuilder
                .addHeader(font,
                        TAMIN_REPORT_TITTLE,
                        buildListName("استان", paymentGroupResult.getSystem().systemType()),
                        buildTitle("تاریخ پرداخت: ", paymentGroupResult.getFromDate(), paymentGroupResult.getToDate()),
                        paymentGroupResult.getTitle()
                )

                .addEmptyLine()

                .addLogo(logo)
                .addTable(buildPaymentDetailAggregateResult(
                        list,
                        new float[]{1, 3, 2, 1, 1},
                        new String[]{ROW, CODE, PROVINCE_NAME, AMOUNT, COUNT},
                        font)
                )
                .build();
    }

    @Override
    public String PaymentGroupDetailByBranch(List<PaymentGroupDetailCalculateBranchReportDTO> branchReportDTOS, PaymentGroupResult paymentGroupResult) throws Exception {

        Font font = pdfHelper.loadFont(B_NAZANIN_FONT_PATH, FONT_SIZE_10);
        Image logo = pdfHelper.loadImage(TAMIN_LOGO_PATH, 50, 50);
        PdfBuilder pdfBuilder = new PdfBuilder(pdfHelper);

        return pdfBuilder
                .addHeader(font,
                        TAMIN_REPORT_TITTLE,
                        buildListName(" شعبه", paymentGroupResult.getSystem().systemType()),
                        buildTitle("تاریخ پرداخت: ", paymentGroupResult.getFromDate(), paymentGroupResult.getToDate()),
                        paymentGroupResult.getTitle()
                )
                .addEmptyLine()
                .addLogo(logo)
                .addTable(buildPaymentDetailAggregateBranchResult(
                        branchReportDTOS,
                        new float[]{1, 3, 2, 1, 1},
                        new String[]{ROW, CODE, BRANCH_NAME, AMOUNT, COUNT},
                        font)
                )
                .build();
    }

    private String buildListName(String based, SystemTypeEnum systemType) {
        return String.format("گزارش پرداخت %s به تفکیک %s", systemType.getPersianName(), based);
    }

    private String buildTitle(String text, LocalDate fromDate, LocalDate toDate) {
        return String.format("%s %s      لغایت      %s", text, PersianDateUtils.convertToShamsi(fromDate),
                PersianDateUtils.convertToShamsi(toDate));
    }

    private PdfPTable buildPaymentDetailAggregateBranchResult(List<PaymentGroupDetailCalculateBranchReportDTO> list, float[] columnWidths, String[] headers, Font font) {
        PdfPTable table = pdfHelper.createTable(columnWidths);
        pdfHelper.addHeaderRowTable(table, font, 5f, headers);

        long totalCount = 0;
        long totalSum = 0;

        for (int i = 0; i < list.size(); i++) {
            var row = list.get(i);

            pdfHelper.addRowTable(table, font, 5f,
                    String.valueOf(i + 1),
                    row.branchCode(),
                    row.branchName(),
                    String.valueOf(row.sumAmount()),
                    String.valueOf(row.count())
            );

            totalSum += row.sumAmount();
            totalCount += row.count();
        }

        addCustomRow(table,
                pdfHelper.createCell(AMOUNT_TOTAL, font, 5f, 3),
                pdfHelper.createCell(String.valueOf(totalSum), font, 5f),
                pdfHelper.createCell(String.valueOf(totalCount), font, 5f)
        );

        return table;
    }


    private PdfPTable buildPaymentDetailAggregateResult(List<PaymentGroupDetailCalculateProvinceReportDTO> list, float[] columnWidths, String[] headers, Font font) {
        PdfPTable table = pdfHelper.createTable(columnWidths);
        pdfHelper.addHeaderRowTable(table, font, 5f, headers);

        long totalCount = 0;
        long totalSum = 0;

        for (int i = 0; i < list.size(); i++) {
            var row = list.get(i);

            pdfHelper.addRowTable(table, font, 5f,
                    String.valueOf(i + 1),
                    row.provinceCode(),
                    row.provinceName(),
                    String.valueOf(row.sumAmount()),
                    String.valueOf(row.count())
            );

            totalSum += row.sumAmount();
            totalCount += row.count();
        }

        addCustomRow(table,
                pdfHelper.createCell(AMOUNT_TOTAL, font, 5f, 3),
                pdfHelper.createCell(String.valueOf(totalSum), font, 5f),
                pdfHelper.createCell(String.valueOf(totalCount), font, 5f)
        );

        return table;
    }

    private void addCustomRow(PdfPTable table, PdfPCell... cells) {
        for (PdfPCell cell : cells) {
            table.addCell(cell);
        }
    }

}
