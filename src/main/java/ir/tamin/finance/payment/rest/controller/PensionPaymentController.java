package ir.tamin.finance.payment.rest.controller;

import ir.tamin.finance.payment.domain.ApiResponse;
import ir.tamin.finance.payment.domain.search.PagedResult;
import ir.tamin.finance.payment.dto.payment.PensionPaymentReportByPersonResult;
import ir.tamin.finance.payment.dto.payment.PensionPaymentResult;
import ir.tamin.finance.payment.rest.controller.swagger.PensionPaymentDocument;
import ir.tamin.finance.payment.rest.dto.PagedRequest;
import ir.tamin.finance.payment.rest.dto.common.FileResponse;
import ir.tamin.finance.payment.rest.dto.payment.PensionPaymentRequest;
import ir.tamin.finance.payment.rest.dto.payment.list.CreatePensionPaymentListRequest;
import ir.tamin.finance.payment.rest.dto.payment.report.PensionPaymentReportByPersonRequest;
import ir.tamin.finance.payment.rest.mapper.CreatePaymentListMapper;
import ir.tamin.finance.payment.rest.mapper.PagedRestMapper;
import ir.tamin.finance.payment.rest.mapper.PensionPaymentRestMapper;
import ir.tamin.finance.payment.service.PensionPaymentService;
import ir.tamin.finance.payment.util.MessageResourceHelper;
import ir.tamin.springframework.security.annotation.RolesAllowed;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static ir.tamin.finance.payment.constant.GeneralConstants.PDF_MIME_TYPE;
import static ir.tamin.finance.payment.constant.Messages.PENSION_PAYMENT_CREATION_SUCCESSFULLY_MESSAGE;
import static ir.tamin.finance.payment.constant.RoleConstants.ADMIN;
import static ir.tamin.finance.payment.constant.RoleConstants.OWNER;

@RestController
@RequestMapping(value = "/${central-payment.version}/pension-payments")
@RequiredArgsConstructor
public class PensionPaymentController implements PensionPaymentDocument {

    private final PensionPaymentService pensionPaymentService;
    private final PensionPaymentRestMapper paymentRestMapper;
    private final MessageResourceHelper messageResourceHelper;
    private final CreatePaymentListMapper createPaymentListMapper;
    private final PensionPaymentRestMapper pensionPaymentRestMapper;
    private final PagedRestMapper pagedRestMapper;

    @RolesAllowed({ADMIN, OWNER})
    @PostMapping
    public ApiResponse<PensionPaymentResult> create(@RequestBody @Valid PensionPaymentRequest request) {
        PensionPaymentResult result = pensionPaymentService.createPensionPayment(paymentRestMapper.toCommand(request));
        return ApiResponse.created(result, messageResourceHelper.getMessage(PENSION_PAYMENT_CREATION_SUCCESSFULLY_MESSAGE));
    }

    @RolesAllowed({ADMIN, OWNER})
    @GetMapping("/{id}")
    public ApiResponse<PensionPaymentResult> getById(@PathVariable Long id) {
        PensionPaymentResult result = pensionPaymentService.getPensionPaymentById(id);
        return ApiResponse.ok(result);
    }

    @RolesAllowed({ADMIN, OWNER})
    @PostMapping("/search/bank-province/pdf")
    public ApiResponse<FileResponse> generatePDFByBankAndProvince(
            @Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest) {
        var command = createPaymentListMapper.toCommand(createPensionPaymentListRequest);
        var base64String = pensionPaymentService.generatePensionPaymentPdfByBankProvince(command);
        return ApiResponse.ok(new FileResponse(base64String, PDF_MIME_TYPE));
    }

    @RolesAllowed({ADMIN, OWNER})
    @PostMapping("/search/bank-branch/pdf")
    public ApiResponse<FileResponse> generatePDFByBankAndBranch(
            @Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest) {
        var command = createPaymentListMapper.toCommand(createPensionPaymentListRequest);
        var base64String = pensionPaymentService.generatePensionPaymentPdfByBankBranch(command);
        return ApiResponse.ok(new FileResponse(base64String, PDF_MIME_TYPE));
    }

    @RolesAllowed({ADMIN, OWNER})
    @PostMapping("/search/bank-branch-alphabet/pdf")
    public ApiResponse<FileResponse> generatePDFByBankAndBranchAndAlphabet(
            @Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest) {
        var command = createPaymentListMapper.toCommand(createPensionPaymentListRequest);
        var base64String = pensionPaymentService.generatePensionPaymentPdfByBankBranchAlphabet(command);
        return ApiResponse.ok(new FileResponse(base64String, PDF_MIME_TYPE));
    }

    @RolesAllowed({ADMIN, OWNER})
    @PostMapping("/search/bank-province-alphabet/pdf")
    public ApiResponse<FileResponse> generatePDFByBankAndProvinceAndAlphabet(
            @Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest) {
        var command = createPaymentListMapper.toCommand(createPensionPaymentListRequest);
        var base64String = pensionPaymentService.generatePensionPaymentPdfByBankProvinceAlphabet(command);
        return ApiResponse.ok(new FileResponse(base64String, PDF_MIME_TYPE));
    }

    @RolesAllowed({ADMIN, OWNER})
    @PostMapping("/search/people/pdf")
    public ApiResponse<FileResponse> generatePDFByPeople(
            @Valid @RequestBody CreatePensionPaymentListRequest createPensionPaymentListRequest) {
        var command = createPaymentListMapper.toCommand(createPensionPaymentListRequest);
        var base64String = pensionPaymentService.generatePensionPaymentPdfByPeople(command);
        return ApiResponse.ok(new FileResponse(base64String, PDF_MIME_TYPE));
    }

    @RolesAllowed({ADMIN, OWNER})
    @PostMapping("/search/person")
    public ApiResponse<PagedResult<PensionPaymentReportByPersonResult>> getDetailedReportByPerson(
            @Valid @RequestBody PensionPaymentReportByPersonRequest request, @ModelAttribute PagedRequest pagedRequest) {
        var pagedCommand = pagedRestMapper.toCommand(pagedRequest);
        var requestCommand = pensionPaymentRestMapper.toPensionPaymentReportByPersonCommand(request);
        var report = pensionPaymentService.getDetailedReportByPerson(requestCommand, pagedCommand.pageRequest());
        return ApiResponse.ok(report);
    }
}
