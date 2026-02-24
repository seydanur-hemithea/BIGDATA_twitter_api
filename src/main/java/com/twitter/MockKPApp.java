package com.twitter;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;
import org.bson.Document;
import twitter4j.TwitterException;

import java.util.Properties;

public class MockKPApp {
    public static void main(String[] args) throws TwitterException {
        Properties props = new Properties();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "HOSTNUM:9093");
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, new StringSerializer().getClass().getName());
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, new StringSerializer().getClass().getName());
        KafkaProducer<String, String> producer = new KafkaProducer<String, String>(props);

        Document fakeTweet1 = new Document()
                .append("tweet_id", 1L)
                .append("text", "Büyük veri geleceğin petrolü!")
                .append("screen_name", "data_guru")
                .append("followers_count", 1200)
                .append("friends_count", 300)
                .append("popularity", 50);

        Document fakeTweet2 = new Document()
                .append("tweet_id", 2L)
                .append("text", "Makine öğrenmesi ile büyük veri analizi harika sonuçlar veriyor.")
                .append("screen_name", "ml_researcher")
                .append("followers_count", 800)
                .append("friends_count", 150)
                .append("popularity", 30);
        ProducerRecord<String, String> rec1 = new ProducerRecord<>(
                "twitter-search",
                "1", // key
                fakeTweet1.toJson() // value
        );

        ProducerRecord<String, String> rec2 = new ProducerRecord<>(
                "twitter-search",
                "2", // key
                fakeTweet2.toJson() // value
        );

        producer.send(rec1);
        producer.send(rec2);
        producer.close();

    }}
