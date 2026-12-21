package ir.tamin.finance.payment.configuration.kafka;


import com.google.protobuf.Message;
import ir.tamin.finance.payment.proto.club.CustomerClubPayment;
import ir.tamin.finance.payment.proto.pension.PensionPayment;
import ir.tamin.finance.payment.proto.salary.SalaryPayment;
import ir.tamin.finance.payment.util.proto.ProtobufDeserializer;
import ir.tamin.finance.payment.util.proto.ProtobufSerializer;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import org.springframework.kafka.support.serializer.JsonSerializer;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class KafkaConfig {

    @Value("${spring.kafka.bootstrap-servers}")
    private String bootstrapServers;
    @Value("${spring.kafka.consumer.group.id:central-payment}")
    private String groupId;


    private Map<String, Object> producerProps(Class<?> valueSerializer) {
        Map<String, Object> p = new HashMap<>();
        p.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        p.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        p.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, valueSerializer);
        return p;
    }

    private Map<String, Object> consumerProps(String groupId) {
        Map<String, Object> p = new HashMap<>();
        p.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        p.put(ConsumerConfig.GROUP_ID_CONFIG, groupId);
        p.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
        p.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        return p;
    }

    @Bean
    public KafkaTemplate<String, Object> jsonKafkaTemplate() {
        return new KafkaTemplate<>(new DefaultKafkaProducerFactory<>(
                producerProps(JsonSerializer.class)));
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, Object> jsonListenerFactory() {
        JsonDeserializer<Object> deserializer = new JsonDeserializer<>();
        deserializer.addTrustedPackages("ir.tamin.finance.payment.dto.kafka");
        var factory = new ConcurrentKafkaListenerContainerFactory<String, Object>();
        factory.setConsumerFactory(new DefaultKafkaConsumerFactory<>(
                consumerProps(groupId), new StringDeserializer(), deserializer));
        return factory;
    }


    @Bean
    public KafkaTemplate<String, Message> protoKafkaTemplate() {
        return new KafkaTemplate<>(new DefaultKafkaProducerFactory<>(
                producerProps(ProtobufSerializer.class)));
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, CustomerClubPayment> customerClubPaymentListenerFactory() {
        return protoFactory(CustomerClubPayment.parser(), groupId);
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, PensionPayment> pensionPaymentListenerFactory() {
        return protoFactory(PensionPayment.parser(), groupId);
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, SalaryPayment> salaryPaymentListenerFactory() {
        return protoFactory(SalaryPayment.parser(), groupId);
    }


/*    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, Customer> customerListenerFactory() {
        return protoFactory(Customer.parser(), "customer-group");
    }*/

    private <T extends Message> ConcurrentKafkaListenerContainerFactory<String, T> protoFactory(
            com.google.protobuf.Parser<T> parser, String groupId) {
        var factory = new ConcurrentKafkaListenerContainerFactory<String, T>();
        factory.setConsumerFactory(new DefaultKafkaConsumerFactory<>(
                consumerProps(groupId), new StringDeserializer(),
                new ProtobufDeserializer<>(parser)));
        return factory;
    }
}
