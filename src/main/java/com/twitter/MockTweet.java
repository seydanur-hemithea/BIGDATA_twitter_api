package com.twitter;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.Arrays;

public class MockTweet {
    public static void main(String[] args) {
        // 1. MongoDB bağlantısı
        MongoClient mongoClient = MongoClients.create(
                "mongodb://admin:admin123@138.68.167.153:27017/twitterDB?authSource=admin"
        );

        MongoDatabase twitterDB = mongoClient.getDatabase("twitterDB");
        MongoCollection<Document> searchTwitterCol = twitterDB.getCollection("tweetSearch");

        // 2. Sahte tweet verileri oluştur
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

        searchTwitterCol.insertMany(Arrays.asList(fakeTweet1, fakeTweet2));
        System.out.println("Mock tweetler MongoDB'ye kaydedildi!");
    }

}
