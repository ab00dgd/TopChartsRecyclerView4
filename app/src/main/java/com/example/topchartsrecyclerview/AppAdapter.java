package com.example.topchartsrecyclerview;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import com.example.topchartsrecyclerview.AppModel; // هذا السطر مهم

public class AppAdapter extends RecyclerView.Adapter<AppAdapter.ViewHolder> {

    List<AppModel> list;

    public AppAdapter(List<AppModel> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_app, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        AppModel app = list.get(position);

        holder.txtRank.setText(String.valueOf(app.rank));
        holder.txtName.setText(app.name);
        holder.txtCategory.setText(app.category);
        holder.txtRating.setText(app.rating);
        holder.imgApp.setImageResource(app.image);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtRank, txtName, txtCategory, txtRating;
        ImageView imgApp;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtRank = itemView.findViewById(R.id.txtRank);
            txtName = itemView.findViewById(R.id.txtName);
            txtCategory = itemView.findViewById(R.id.txtCategory);
            txtRating = itemView.findViewById(R.id.txtRating);
            imgApp = itemView.findViewById(R.id.imgApp);
        }
    }
}
