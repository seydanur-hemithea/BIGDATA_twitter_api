package com.twitter;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;
import org.bson.Document;
import twitter4j.*;
import twitter4j.conf.ConfigurationBuilder;

import java.util.List;
import java.util.Properties;

public class KafkaProducerApp {
    public static void main(String[] args) throws TwitterException {
        Properties props = new Properties();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "HOSTNUM:9093");
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, new StringSerializer().getClass().getName());
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, new StringSerializer().getClass().getName());

        KafkaProducer<String, String> producer = new KafkaProducer<String, String>(props);

        ConfigurationBuilder cb = new ConfigurationBuilder();
        cb.setDebugEnabled(true)
                .setOAuthConsumerKey("YOUR_CONSUMER_KEY")
                .setOAuthConsumerSecret("YOUR_CONSUMER_SECRET")
                .setOAuthAccessToken("YOUR_ACCESS_TOKEN")
                .setOAuthAccessTokenSecret("YOUR_ACCESS_TOKEN_SECRET");

        TwitterFactory tf = new TwitterFactory(cb.build());
        Twitter twitter = tf.getInstance();


        // Kullanıcı timeline
        List<Status> statuses = twitter.timelines().getUserTimeline("aliveli");
        Query query = new Query("büyük veri");
        query.setLang("tr");
        query.setCount(100);
        query.setResultType(Query.ResultType.popular);

        // 2. Arama yap
        QueryResult result = twitter.search(query);


        for (Status st : result.getTweets()) {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("screen_name", st.getUser().getScreenName());
            jsonObject.put("twit", st.getText());
            jsonObject.put("create_date", st.getCreatedAt().getTime());
            jsonObject.put("followers_count", st.getUser().getFollowersCount());
            jsonObject.put("friends_count", st.getUser().getFriendsCount());
            jsonObject.put("description", st.getUser().getDescription());
            jsonObject.put("popularity", st.getFavoriteCount());
            // daha alınıbileck örnekler artırılabilir
            ProducerRecord<String, String> rec = new ProducerRecord<String, String>("twitter-search", jsonObject.toString());
            producer.send(rec);

        }
    }
}