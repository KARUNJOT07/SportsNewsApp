package com.example.sportsnewsapp;

import java.util.ArrayList;
import java.util.List;

public class NewsRepository {

    public static List<NewsItem> getAllNews() {
        List<NewsItem> list = new ArrayList<>();

        // Featured items (top stories)
        list.add(new NewsItem(1, "World Cup Final Tonight", "The biggest football final of the year is here.", R.drawable.sports1, "Football", true));
        list.add(new NewsItem(2, "NBA Playoffs Heat Up", "Lakers face off against Celtics tonight.", R.drawable.sports2, "Basketball", true));
        list.add(new NewsItem(3, "Cricket World Cup Update", "India wins crucial match against Australia.", R.drawable.sports3, "Cricket", true));

        // Regular news items
        list.add(new NewsItem(4, "Messi Scores Hat-trick", "Argentina star scores three goals in friendly match.", R.drawable.sports4, "Football", false));
        list.add(new NewsItem(5, "Curry Breaks Record", "Stephen Curry sets new three-point record.", R.drawable.sports5, "Basketball", false));
        list.add(new NewsItem(6, "Test Cricket Returns", "Five-day test series begins next week.", R.drawable.sports1, "Cricket", false));
        list.add(new NewsItem(7, "Premier League Update", "Manchester City extends winning streak.", R.drawable.sports2, "Football", false));
        list.add(new NewsItem(8, "NBA Trade News", "Major trade shakes up Eastern Conference.", R.drawable.sports3, "Basketball", false));
        list.add(new NewsItem(9, "IPL Auction Highlights", "Top players bought for record amounts.", R.drawable.sports4, "Cricket", false));

        return list;
    }
}
