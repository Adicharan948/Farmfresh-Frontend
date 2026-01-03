package com.example.farmfresh;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import com.example.farmfresh.model.Review;

import java.util.ArrayList;
import java.util.List;

public class RatingsReviewsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ratings_reviews);

        RecyclerView reviewsRecyclerView = findViewById(R.id.reviews_recycler_view);
        reviewsRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Review> reviewList = new ArrayList<>();
        reviewList.add(new Review("Ankit Kumar", 4.5f, "The vegetables were fresh and of high quality. I'm very satisfied with my purchase.", ""));
        reviewList.add(new Review("Rahul Sharma", 4.0f, "Good quality products, but the delivery was a bit late.", ""));
        reviewList.add(new Review("Priya Singh", 5.0f, "Excellent service and fresh produce. I highly recommend this farm.", ""));

        ReviewAdapter adapter = new ReviewAdapter(reviewList);
        reviewsRecyclerView.setAdapter(adapter);
    }
}