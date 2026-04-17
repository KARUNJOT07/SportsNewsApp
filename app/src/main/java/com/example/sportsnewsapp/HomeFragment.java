package com.example.sportsnewsapp; // <-- use YOUR package name

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private NewsAdapter newsAdapter;
    private List<NewsItem> allNews;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        RecyclerView featuredRecycler = view.findViewById(R.id.featured_recycler);
        RecyclerView newsRecycler = view.findViewById(R.id.news_recycler);
        EditText searchBar = view.findViewById(R.id.search_bar);

        allNews = NewsRepository.getAllNews();

        // Featured items (horizontal)
        List<NewsItem> featured = new ArrayList<>();
        for (NewsItem item : allNews) {
            if (item.isFeatured()) featured.add(item);
        }
        FeaturedAdapter featuredAdapter = new FeaturedAdapter(featured, this::openDetail);
        featuredRecycler.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        featuredRecycler.setAdapter(featuredAdapter);

        // News items (vertical)
        List<NewsItem> regular = new ArrayList<>();
        for (NewsItem item : allNews) {
            if (!item.isFeatured()) regular.add(item);
        }
        newsAdapter = new NewsAdapter(regular, this::openDetail);
        newsRecycler.setLayoutManager(new LinearLayoutManager(getContext()));
        newsRecycler.setAdapter(newsAdapter);

        // Search filter
        searchBar.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterNews(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        return view;
    }

    private void filterNews(String query) {
        List<NewsItem> filtered = new ArrayList<>();
        for (NewsItem item : allNews) {
            if (!item.isFeatured() && item.getCategory().toLowerCase().contains(query.toLowerCase())) {
                filtered.add(item);
            }
        }
        newsAdapter.updateData(filtered);
    }

    private void openDetail(NewsItem item) {
        DetailFragment fragment = DetailFragment.newInstance(item.getId());
        getParentFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit();
    }
}