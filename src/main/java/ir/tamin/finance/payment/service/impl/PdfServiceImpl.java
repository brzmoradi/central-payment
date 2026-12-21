package ir.tamin.finance.payment.service.impl;

import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.Image;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import ir.tamin.finance.payment.dto.PagedCommand;
import ir.tamin.finance.payment.dto.PaymentGroupSearchParamsPdf;
import ir.tamin.finance.payment.dto.PaymentSearchParamsPdf;
import ir.tamin.finance.payment.dto.payment.PaymentCalculationByPeopleResult;
import ir.tamin.finance.payment.dto.payment.PaymentCalculationResult;
import ir.tamin.finance.payment.dto.payment.PaymentCalculationWithAlphabetResult;
import ir.tamin.finance.payment.dto.payment.PaymentPdfReportResult;
import ir.tamin.finance.payment.dto.payment.group.PaymentGroupResult;
import ir.tamin.finance.payment.enums.SystemTypeEnum;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.finance.payment.service.PdfService;
import ir.tamin.finance.payment.util.PdfBuilder;
import ir.tamin.finance.payment.util.PdfHelper;
import ir.tamin.finance.payment.util.PersianDateUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;

import static ir.tamin.finance.payment.constant.PdfConstants.ALPHABET;
import static ir.tamin.finance.payment.constant.PdfConstants.AMOUNT;
import static ir.tamin.finance.payment.constant.PdfConstants.AMOUNT_SUM;
import static ir.tamin.finance.payment.constant.PdfConstants.AMOUNT_TOTAL;
import static ir.tamin.finance.payment.constant.PdfConstants.BANK;
import static ir.tamin.finance.payment.constant.PdfConstants.BANK_NAME;
import static ir.tamin.finance.payment.constant.PdfConstants.BRANCH_NAME;
import static ir.tamin.finance.payment.constant.PdfConstants.B_NAZANIN_FONT_PATH;
import static ir.tamin.finance.payment.constant.PdfConstants.CHEQUE_DATE;
import static ir.tamin.finance.payment.constant.PdfConstants.CHEQUE_NUMBER;
import static ir.tamin.finance.payment.constant.PdfConstants.CODE;
import static ir.tamin.finance.payment.constant.PdfConstants.COUNT;
import static ir.tamin.finance.payment.constant.PdfConstants.DEFAULT_PADDING;
import static ir.tamin.finance.payment.constant.PdfConstants.DESCRIPTION;
import static ir.tamin.finance.payment.constant.PdfConstants.FIRST_NAME;
import static ir.tamin.finance.payment.constant.PdfConstants.FONT_SIZE_10;
import static ir.tamin.finance.payment.constant.PdfConstants.LAST_NAME;
import static ir.tamin.finance.payment.constant.PdfConstants.NATIONAL_CODE;
import static ir.tamin.finance.payment.constant.PdfConstants.PAYMENT_AMOUNT;
import static ir.tamin.finance.payment.constant.PdfConstants.PROVINCE_NAME;
import static ir.tamin.finance.payment.constant.PdfConstants.ROW;
import static ir.tamin.finance.payment.constant.PdfConstants.SIGN;
import static ir.tamin.finance.payment.constant.PdfConstants.TAMIN_LOGO_PATH;
import static ir.tamin.finance.payment.constant.PdfConstants.TAMIN_REPORT_TITTLE;
import static ir.tamin.finance.payment.exception.ExceptionKeyMessages.SEARCH_PARAMS_INVALID_EXCEPTION;


@RequiredArgsConstructor
@Service
public class PdfServiceImpl implements PdfService {

    private final PdfHelper pdfHelper;

    @Override
    public void checkDateFilters(PagedCommand pagedCommand, String fromDate, String toDate) {
        var filterSize = 0;
        if (Objects.nonNull(pagedCommand.filter())) {
            filterSize = pagedCommand.filter().getFilters().stream()
                    .filter(filter -> filter.getProperty().equals(fromDate) ||
                            filter.getProperty().equals(toDate))
                    .toList()
                    .size();
        }

        if (filterSize < 2) {
            throw new BadRequestException(SEARCH_PARAMS_INVALID_EXCEPTION, fromDate, toDate);
        }
    }

    @Override
    public String generatePaymentGroupPdfBankBased(List<PaymentGroupResult> list, PaymentGroupSearchParamsPdf searchParams) {
        Font font = pdfHelper.loadFont(B_NAZANIN_FONT_PATH, FONT_SIZE_10);
        Image logo = pdfHelper.loadImage(TAMIN_LOGO_PATH, 40, 40);
        PdfBuilder pdfBuilder = new PdfBuilder(pdfHelper);

        return pdfBuilder
                .addHeader(font,
                        TAMIN_REPORT_TITTLE,
                        buildListName(searchParams, " به تفکیک بانک"),
                        buildTitle("دوره عملکرد : ", searchParams.getFromDate(), searchParams.getToDate()),
                        buildChequeTitle(searchParams)
                )
                .addEmptyLine()
                .addLogo(logo)
                .addTable(buildPaymentGroupTable(
                        list,
                        new float[]{3, 1, 2, 2, 2, 1},
                        new String[]{ROW, BANK_NAME, CHEQUE_NUMBER, CHEQUE_DATE, COUNT, AMOUNT_SUM},
                        font,
                        row -> row.getBank().title()))
                .addEmptyLine()
                .addEmptyLine()
                .addTable(buildSubTable(font))
                .build();
    }

    @Override
    public String generatePaymentGroupPdfMartyrFoundationBased(List<PaymentGroupResult> list, PaymentGroupSearchParamsPdf searchParams) {
        Font font = pdfHelper.loadFont(B_NAZANIN_FONT_PATH, FONT_SIZE_10);
        Image logo = pdfHelper.loadImage(TAMIN_LOGO_PATH, 40, 40);
        PdfBuilder pdfBuilder = new PdfBuilder(pdfHelper);

        return pdfBuilder
                .addHeader(font,
                        TAMIN_REPORT_TITTLE,
                        buildListName(searchParams, " برای بنیاد شهید"),
                        buildTitle("دوره عملکرد : ", searchParams.getFromDate(), searchParams.getToDate()),
                        buildChequeTitle(searchParams)
                )
                .addEmptyLine()
                .addLogo(logo)
                .addTable(buildPaymentGroupTable(
                        list,
                        new float[]{3, 1, 2, 2, 2, 1},
                        new String[]{ROW, DESCRIPTION, CHEQUE_NUMBER, CHEQUE_DATE, COUNT, AMOUNT_SUM},
                        font,
                        row -> "بنیاد شهید"))
                .addText(
                        String.format("مبلغ فوق الذکر به حساب جاری %s به نام بنیاد شهید و امور ایثارگران نزد بانک مرکزی ایران واریز گردد.", searchParams.getAccountNumber()),
                        font,
                        Element.ALIGN_LEFT
                )
                .addEmptyLine()
                .addEmptyLine()
                .addTable(buildSubTable(font))
                .build();
    }

    @Override
    public String generateProvincesPaymentsPdf(List<PaymentPdfReportResult> list, PaymentSearchParamsPdf searchParams) {
        Font font = pdfHelper.loadFont(B_NAZANIN_FONT_PATH, FONT_SIZE_10);
        Image logo = pdfHelper.loadImage(TAMIN_LOGO_PATH, 50, 50);
        PdfBuilder pdfBuilder = new PdfBuilder(pdfHelper);

        return pdfBuilder
                .addHeader(font,
                        TAMIN_REPORT_TITTLE,
                        buildListName(" استان"),
                        buildTitle("تاریخ پرداخت: ", searchParams.getFromDate(), searchParams.getToDate())
                )
                .addEmptyLine()
                .addLogo(logo)
                .addTable(buildPaymentTable(
                        list,
                        new float[]{1, 3, 2, 1, 1},
                        new String[]{ROW, CODE, PROVINCE_NAME, AMOUNT, COUNT},
                        font)
                )
                .build();
    }

    @Override
    public String generateBranchesPaymentsPdf(List<PaymentPdfReportResult> list, PaymentSearchParamsPdf searchParams) {
        Font font = pdfHelper.loadFont(B_NAZANIN_FONT_PATH, FONT_SIZE_10);
        Image logo = pdfHelper.loadImage(TAMIN_LOGO_PATH, 50, 50);
        PdfBuilder pdfBuilder = new PdfBuilder(pdfHelper);

        return pdfBuilder
                .addHeader(font,
                        TAMIN_REPORT_TITTLE,
                        buildListName(" شعبه"),
                        buildTitle("تاریخ پرداخت: ", searchParams.getFromDate(), searchParams.getToDate())
                )
                .addEmptyLine()
                .addLogo(logo)
                .addTable(buildPaymentTable(
                        list,
                        new float[]{1, 3, 2, 1, 1},
                        new String[]{ROW, CODE, BRANCH_NAME, AMOUNT, COUNT},
                        font)
                )
                .build();
    }

    @Override
    public String generatePaymentPdfByBankAndCustomField(List<PaymentCalculationResult> list, String listName,
                                                         String customField, SystemTypeEnum systemTypeEnum) {
        Font font = pdfHelper.loadFont(B_NAZANIN_FONT_PATH, FONT_SIZE_10);
        PdfBuilder pdfBuilder = new PdfBuilder(pdfHelper);

        return pdfBuilder
                .addHeader(font, buildListName(listName, systemTypeEnum))
                .addEmptyLine()
                .addTable(buildPaymentTableByBankAndCustomField(
                                list,
                                new float[]{3, 1, 2, 2, 1},
                                new String[]{ROW, BANK, customField, COUNT, AMOUNT},
                                font
                        )
                )
                .build();
    }


    @Override
    public String generatePaymentPdfByBankAndAlphabetAndCustomField(List<PaymentCalculationWithAlphabetResult> list, String listName,
                                                                    String customField, SystemTypeEnum systemTypeEnum) {
        Font font = pdfHelper.loadFont(B_NAZANIN_FONT_PATH, FONT_SIZE_10);
        PdfBuilder pdfBuilder = new PdfBuilder(pdfHelper);

        return pdfBuilder
                .addHeader(font, buildListName(listName, systemTypeEnum))
                .addEmptyLine()
                .addTable(buildPaymentTableByBankAndAlphabetAndCustomField(
                                list,
                                new float[]{3, 1, 2, 2, 2, 1},
                                new String[]{ROW, BANK, customField, ALPHABET, COUNT, AMOUNT},
                                font
                        )
                )
                .build();
    }

    @Override
    public String generatePensionPaymentsPdfByPeople(List<PaymentCalculationByPeopleResult> list, SystemTypeEnum systemTypeEnum) {
        Font font = pdfHelper.loadFont(B_NAZANIN_FONT_PATH, FONT_SIZE_10);
        PdfBuilder pdfBuilder = new PdfBuilder(pdfHelper);

        return pdfBuilder
                .addHeader(font, buildPeopleListName(systemTypeEnum))
                .addEmptyLine()
                .addTable(buildPaymentTableByPeople(
                                list,
                                new float[]{3, 1, 2, 2, 2, 1},
                                new String[]{ROW, FIRST_NAME, LAST_NAME, NATIONAL_CODE, BANK_NAME, PAYMENT_AMOUNT},
                                font
                        )
                )
                .build();
    }

    private String buildTitle(String text, Long fromDate, Long toDate) {
        return String.format("%s %s      لغایت      %s", text, PersianDateUtils.convertToFormattedDate(fromDate),
                PersianDateUtils.convertToFormattedDate(toDate));
    }

    private String buildTitle(String text, LocalDate fromDate, LocalDate toDate) {
        return String.format("%s %s      لغایت      %s", text, PersianDateUtils.convertToShamsi(fromDate),
                PersianDateUtils.convertToShamsi(toDate));
    }

    private String buildListName(PaymentGroupSearchParamsPdf searchParams, String based) {
        return String.format("لیست پرداخت %s", searchParams.getSystemType().getPersianName() + based);
    }

    private String buildListName(String based) {
        return String.format("گزارش پرداخت به تفکیک %s", based);
    }

    private String buildListName(String based, SystemTypeEnum systemType) {
        return String.format("گزارش پرداخت %s به تفکیک %s", systemType.getPersianName(), based);
    }

    private String buildPeopleListName(SystemTypeEnum systemType) {
        return String.format("گزارش پرداخت %s به تفکیک ریز نفرات", systemType.getPersianName());
    }

    private String buildChequeTitle(PaymentGroupSearchParamsPdf searchParams) {
        return Objects.nonNull(searchParams.getChequeFromDate()) && Objects.nonNull(searchParams.getChequeToDate()) ?
                buildTitle("تاریخ چک : ", searchParams.getChequeFromDate(), searchParams.getChequeToDate()) : null;
    }

    private PdfPTable buildPaymentGroupTable(List<PaymentGroupResult> list, float[] columnWidths, String[] headers, Font font,
                                             Function<PaymentGroupResult, String> secondColumnMapper) {
        PdfPTable table = pdfHelper.createTable(columnWidths);
        pdfHelper.addHeaderRowTable(table, font, 5f, headers);

        long totalCount = 0;
        long totalSum = 0;

        for (int i = 0; i < list.size(); i++) {
            PaymentGroupResult row = list.get(i);
            var cheque = row.getCheque();

            pdfHelper.addRowTable(table, font, 5f,
                    String.valueOf(i + 1),
                    secondColumnMapper.apply(row),
                    cheque != null ? cheque.chequeNumber() : "",
                    cheque != null ? PersianDateUtils.convertToShamsi(cheque.chequeDate()) : "",
                    String.valueOf(row.getPaymentCount()),
                    String.valueOf(row.getPaymentSum())
            );

            totalCount += row.getPaymentCount();
            totalSum += row.getPaymentSum();
        }

        addCustomRow(table,
                pdfHelper.createCell(AMOUNT_TOTAL, font, 5f, 4),
                pdfHelper.createCell(String.valueOf(totalCount), font, 5f),
                pdfHelper.createCell(String.valueOf(totalSum), font, 5f, 2)
        );

        return table;
    }

    private PdfPTable buildPaymentTable(List<PaymentPdfReportResult> list, float[] columnWidths, String[] headers, Font font) {
        PdfPTable table = pdfHelper.createTable(columnWidths);
        pdfHelper.addHeaderRowTable(table, font, 5f, headers);

        long totalCount = 0;
        long totalSum = 0;

        for (int i = 0; i < list.size(); i++) {
            PaymentPdfReportResult row = list.get(i);

            pdfHelper.addRowTable(table, font, 5f,
                    String.valueOf(i + 1),
                    row.code(),
                    row.name(),
                    String.valueOf(row.sum()),
                    String.valueOf(row.count())
            );

            totalSum += row.sum();
            totalCount += row.count();
        }

        addCustomRow(table,
                pdfHelper.createCell(AMOUNT_TOTAL, font, 5f, 3),
                pdfHelper.createCell(String.valueOf(totalSum), font, 5f),
                pdfHelper.createCell(String.valueOf(totalCount), font, 5f)
        );

        return table;
    }

    private PdfPTable buildPaymentTableByBankAndCustomField(List<PaymentCalculationResult> list,
                                                            float[] columnWidths, String[] headers, Font font) {
        PdfPTable table = pdfHelper.createTable(columnWidths);
        pdfHelper.addHeaderRowTable(table, font, 5f, headers);

        long totalCount = 0;
        long totalSum = 0;

        for (int i = 0; i < list.size(); i++) {
            PaymentCalculationResult row = list.get(i);

            pdfHelper.addRowTable(table, font, 5f,
                    String.valueOf(i + 1),
                    row.getBankName(),
                    row.getCustomField(),
                    String.valueOf(row.getCount()),
                    String.valueOf(row.getSum())
            );

            totalSum += row.getSum();
            totalCount += row.getCount();
        }

        addCustomRow(table,
                pdfHelper.createCell(AMOUNT_TOTAL, font, 5f, 3),
                pdfHelper.createCell(String.valueOf(totalCount), font, 5f, 1),
                pdfHelper.createCell(String.valueOf(totalSum), font, 5f, 1)
        );

        return table;

    }

    private PdfPTable buildPaymentTableByBankAndAlphabetAndCustomField(List<PaymentCalculationWithAlphabetResult> list,
                                                                       float[] columnWidths, String[] headers, Font font) {
        PdfPTable table = pdfHelper.createTable(columnWidths);
        pdfHelper.addHeaderRowTable(table, font, 5f, headers);

        long totalCount = 0;
        long totalSum = 0;

        for (int i = 0; i < list.size(); i++) {
            PaymentCalculationWithAlphabetResult row = list.get(i);

            pdfHelper.addRowTable(table, font, 5f,
                    String.valueOf(i + 1),
                    row.getBankName(),
                    row.getCustomField(),
                    row.getAlphabetLetter(),
                    String.valueOf(row.getCount()),
                    String.valueOf(row.getSum())
            );

            totalSum += row.getSum();
            totalCount += row.getCount();
        }

        addCustomRow(table,
                pdfHelper.createCell(AMOUNT_TOTAL, font, 5f, 4),
                pdfHelper.createCell(String.valueOf(totalCount), font, 5f, 1),
                pdfHelper.createCell(String.valueOf(totalSum), font, 5f, 1)
        );

        return table;

    }

    private PdfPTable buildPaymentTableByPeople(List<PaymentCalculationByPeopleResult> list,
                                                float[] columnWidths, String[] headers, Font font) {
        PdfPTable table = pdfHelper.createTable(columnWidths);
        pdfHelper.addHeaderRowTable(table, font, 5f, headers);
        long totalSum = 0;

        for (int i = 0; i < list.size(); i++) {
            PaymentCalculationByPeopleResult row = list.get(i);

            pdfHelper.addRowTable(table, font, 5f,
                    String.valueOf(i + 1),
                    row.firstName(),
                    row.lastName(),
                    row.nationalCode(),
                    row.bank(),
                    String.valueOf(row.amount())
            );

            totalSum += row.amount();
        }

        addCustomRow(table,
                pdfHelper.createCell(AMOUNT_TOTAL, font, 5f, 5),
                pdfHelper.createCell(String.valueOf(totalSum), font, 5f)
        );

        return table;
    }

    private PdfPTable buildSubTable(Font font) {
        PdfPTable table = pdfHelper.createTable(new float[]{2, 2, 2, 2});
        pdfHelper.addHeaderRowTable(table, font, DEFAULT_PADDING, "تهیه کننده", "رييس اداره پرداخت متمرکز", "معاون امور هزینه ها و پرداخت ها", "مدیر کل امور مالی");
        pdfHelper.addRowTable(table, font, 40f, SIGN, SIGN, SIGN, SIGN);

        return table;
    }

    private void addCustomRow(PdfPTable table, PdfPCell... cells) {
        for (PdfPCell cell : cells) {
            table.addCell(cell);
        }
    }
}