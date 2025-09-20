package com.elmansouri;

import com.elmansouri.entites.Order;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;


import java.util.Properties;

public class OrderProducer {

    public static void main(String[] args) throws Exception {
        System.out.println("OrderProducer starting... ");

        //Confihurer le producer
        Properties props = new Properties();
        props.setProperty(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        props.setProperty(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        props.setProperty(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());

        KafkaProducer<String, String> producer = new KafkaProducer<>(props);

        // Créer un order
        Order order = new Order("0100", "Laptop", 2);

        //Convertir en JSON
        ObjectMapper mapper = new ObjectMapper();
        String orderJson = mapper.writeValueAsString(order);

        //Evoyer à kafka
        ProducerRecord<String, String> record = new ProducerRecord<>("orders", orderJson);
        producer.send(record);

        System.out.println("Order envoyé : " + orderJson);
        producer.close();

    }
}
