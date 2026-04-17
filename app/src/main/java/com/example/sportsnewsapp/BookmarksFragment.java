package com.example.sportsnewsapp; // <-- use YOUR package name

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BookmarksFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bookmarks, container, false);

        RecyclerView recycler = view.findViewById(R.id.bookmarks_recycler);

        SharedPreferences prefs = requireContext().getSharedPreferences("bookmarks", 0);
        Set<String> ids = prefs.getStringSet("ids", new HashSet<>());

        List<NewsItem> bookmarked = new ArrayList<>();
        for (NewsItem item : NewsRepository.getAllNews()) {
            if (ids.contains(String.valueOf(item.getId()))) {
                bookmarked.add(item);
            }
        }

        NewsAdapter adapter = new NewsAdapter(bookmarked, item -> {
            DetailFragment fragment = DetailFragment.newInstance(item.getId());
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null)
                    .commit();
        });
        recycler.setLayoutManager(new LinearLayoutManager(getContext()));
        recycler.setAdapter(adapter);

        return view;
    }
}