package com.example.exrecycler;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.VH>{
    private static List<Product> products;

    public ProductAdapter(List<Product> products) {
        this.products = products;
    }

    public void submit(List<Product> newProducts){
        products.addAll(newProducts);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new VH(view);

    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Product product = products.get(position);
        holder.name.setText(product.getName());
        holder.price.setText(product.getPrice());
    }

    @Override
    public int getItemCount() {
        return products.size();
    }

    static class VH extends RecyclerView.ViewHolder{
        TextView name;
        TextView price;

        public VH(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.name);
            price = itemView.findViewById(R.id.price);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int position = getAdapterPosition();
                    if(position != RecyclerView.NO_POSITION){
                        Product product = products.get(position);
                        Context context = itemView.getContext();
                        Intent intent = new Intent(context, ProductDetailsActivity.class);
                        intent.putExtra("PRODUCT_EXTRA", product);
                        context.startActivity(intent);
                    }
                }
                });
            }
            public void bind(Product product){
                name.setText(product.getName());
                price.setText(product.getPrice());
            }
        }
    }


