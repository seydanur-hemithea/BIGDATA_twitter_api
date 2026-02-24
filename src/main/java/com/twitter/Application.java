package com.twitter;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import org.bson.Document;


import twitter4j.*;
import twitter4j.conf.ConfigurationBuilder;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

import java.util.List;




public class Application {
    public static void main(String[] args) throws TwitterException {




        MongoClient mongoClient = MongoClients.create("mongodb://localhost:27017");
        MongoDatabase twitterDB = mongoClient.getDatabase("twitterDB");
        MongoCollection<Document> searchTwitterCol=twitterDB.getCollection("tweetSearch");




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
            JSONObject jsonObject=new JSONObject();
            jsonObject.put("screen_name",st.getUser().getScreenName());
            jsonObject.put("twit",st.getText());
            jsonObject.put("create_date",st.getCreatedAt().getTime());
            jsonObject.put("followers_count",st.getUser().getFollowersCount());
            jsonObject.put("friends_count",st.getUser().getFriendsCount());
            jsonObject.put("description",st.getUser().getDescription());
            jsonObject.put("popularity",st.getFavoriteCount());
            // daha alınıbileck örnekler artırılabilir
            searchTwitterCol.insertOne(Document.parse(jsonObject.toString()));


        }

    }


}
