package com.example.exrecycler;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_details);
        TextView name = findViewById(R.id.product_name);
        TextView price = findViewById(R.id.product_price);
        TextView description = findViewById(R.id.product_description);
        ImageView image = findViewById(R.id.productimg);

        Product product = getIntent().getParcelableExtra("PRODUCT_EXTRA");
        if (product != null) {
            name.setText(product.getName());
            price.setText(product.getPrice());
            description.setText(product.getDescription());
            image.setImageResource(product.getImageID());
        }
        }
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

}
