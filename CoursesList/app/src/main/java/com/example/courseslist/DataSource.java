package com.example.courseslist;


import java.util.ArrayList;
import java.util.List;

public class DataSource {

    public List<Topic> loadTopics() {
        List<Topic> topics = new ArrayList<>();
        topics.add(new Topic(R.string.course_architecture, 58, R.drawable.course_architecture));
        topics.add(new Topic(R.string.course_automotive, 30, R.drawable.course_automotive));
        topics.add(new Topic(R.string.course_biology, 90, R.drawable.course_biology));
        topics.add(new Topic(R.string.course_crafts, 121, R.drawable.course_crafts));
        topics.add(new Topic(R.string.course_business, 78, R.drawable.course_business));
        topics.add(new Topic(R.string.course_culinary, 118, R.drawable.course_culinary));
        topics.add(new Topic(R.string.course_design, 423, R.drawable.course_design));
        topics.add(new Topic(R.string.course_ecology, 28, R.drawable.course_ecology));
        topics.add(new Topic(R.string.course_engineering, 67, R.drawable.course_engineering));
        topics.add(new Topic(R.string.course_fashion, 92, R.drawable.course_fashion));
        topics.add(new Topic(R.string.course_finance, 100, R.drawable.course_finance));
        topics.add(new Topic(R.string.course_film, 165, R.drawable.course_film));
        topics.add(new Topic(R.string.course_gaming, 37, R.drawable.course_gaming));
        topics.add(new Topic(R.string.course_geology, 290, R.drawable.course_geology));
        return topics;
    }
}