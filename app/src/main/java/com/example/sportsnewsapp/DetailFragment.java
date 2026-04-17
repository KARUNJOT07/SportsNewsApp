package com.example.sportsnewsapp; // <-- use YOUR package name

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DetailFragment extends Fragment {

    private static final String ARG_ID = "news_id";

    public static DetailFragment newInstance(int id) {
        DetailFragment fragment = new DetailFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_ID, id);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_detail, container, false);

        int id = getArguments().getInt(ARG_ID);
        NewsItem currentItem = null;
        for (NewsItem item : NewsRepository.getAllNews()) {
            if (item.getId() == id) {
                currentItem = item;
                break;
            }
        }
        if (currentItem == null) return view;

        ImageView image = view.findViewById(R.id.detail_image);
        TextView title = view.findViewById(R.id.detail_title);
        TextView description = view.findViewById(R.id.detail_description);
        Button bookmarkBtn = view.findViewById(R.id.bookmark_button);
        RecyclerView relatedRecycler = view.findViewById(R.id.related_recycler);

        image.setImageResource(currentItem.getImageResId());
        title.setText(currentItem.getTitle());
        description.setText(currentItem.getDescription());

        // Bookmark logic using SharedPreferences
        SharedPreferences prefs = requireContext().getSharedPreferences("bookmarks", 0);
        Set<String> bookmarks = new HashSet<>(prefs.getStringSet("ids", new HashSet<>()));
        String idStr = String.valueOf(currentItem.getId());

        if (bookmarks.contains(idStr)) bookmarkBtn.setText("Bookmarked ✓");

        NewsItem finalItem = currentItem;
        bookmarkBtn.setOnClickListener(v -> {
            Set<String> updated = new HashSet<>(prefs.getStringSet("ids", new HashSet<>()));
            String key = String.valueOf(finalItem.getId());
            if (updated.contains(key)) {
                updated.remove(key);
                bookmarkBtn.setText("Bookmark");
                Toast.makeText(getContext(), "Removed from bookmarks", Toast.LENGTH_SHORT).show();
            } else {
                updated.add(key);
                bookmarkBtn.setText("Bookmarked ✓");
                Toast.makeText(getContext(), "Added to bookmarks", Toast.LENGTH_SHORT).show();
            }
            prefs.edit().putStringSet("ids", updated).apply();
        });

        // Related stories (same category, different item)
        List<NewsItem> related = new ArrayList<>();
        for (NewsItem item : NewsRepository.getAllNews()) {
            if (item.getCategory().equals(currentItem.getCategory()) && item.getId() != currentItem.getId()) {
                related.add(item);
            }
        }
        NewsAdapter adapter = new NewsAdapter(related, item -> {
            DetailFragment fragment = DetailFragment.newInstance(item.getId());
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null)
                    .commit();
        });
        relatedRecycler.setLayoutManager(new LinearLayoutManager(getContext()));
        relatedRecycler.setAdapter(adapter);

        return view;
    }
}