package ir.tamin.finance.payment.service.producer;

import com.google.protobuf.Message;
import ir.tamin.finance.payment.constant.MessageTopics;
import ir.tamin.finance.payment.proto.club.CustomerClubPayment;
import ir.tamin.finance.payment.proto.pension.PensionPayment;
import ir.tamin.finance.payment.proto.salary.SalaryPayment;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class MessageProtoProducer {

    private final KafkaTemplate<String, Message> protoTemplate;

    public MessageProtoProducer(@Qualifier("protoKafkaTemplate") KafkaTemplate<String, Message> protoTemplate) {
        this.protoTemplate = protoTemplate;
    }

    public void sendCustomerClubPayment(CustomerClubPayment person) {
        protoTemplate.send(MessageTopics.CUSTOMER_CLUB_PAYMENT, person);
    }


    public void sendPensionPayment(PensionPayment pensionPayment) {
        protoTemplate.send(MessageTopics.PENSION_PAYMENT, pensionPayment);
    }


    public void sendPensionPayment(SalaryPayment salaryPayment) {
        protoTemplate.send(MessageTopics.SALARY_PAYMENT, salaryPayment);
    }


}
