package ir.tamin.finance.payment.service.consumer;

import ir.tamin.finance.payment.constant.MessageTopics;
import ir.tamin.finance.payment.mapper.consumer.CustomerClubPaymentInsertMapper;
import ir.tamin.finance.payment.proto.club.CustomerClubPayment;
import ir.tamin.finance.payment.service.customerclub.CustomerClubPaymentInsertService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;


@Service
@Slf4j
@RequiredArgsConstructor
public class ClubPaymentMessageConsumerService {
    private final CustomerClubPaymentInsertService customerClubPaymentInsertService;
    private final CustomerClubPaymentInsertMapper customerClubPaymentInsertMapper;

    @KafkaListener(topics = MessageTopics.CUSTOMER_CLUB_PAYMENT,
            groupId = "${kafka.customer.group.id:central-payment}",
            containerFactory = "customerClubPaymentListenerFactory")
    public void onCustomer(CustomerClubPayment payment) {
        var customerClubPaymentCommand = customerClubPaymentInsertMapper.toCommand(payment);
        customerClubPaymentInsertService.create(customerClubPaymentCommand);
    }
}
