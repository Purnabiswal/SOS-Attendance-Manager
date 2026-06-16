package com.app.sss.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.app.sss.Entity.DatabaseEntity;
import com.app.sss.R;

import java.util.List;

public class DatabaseAdapter extends RecyclerView.Adapter<DatabaseAdapter.ViewHolder> {

    private final List<DatabaseEntity> databases;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(DatabaseEntity entity);
    }

    public DatabaseAdapter(List<DatabaseEntity> databases, OnItemClickListener listener) {
        this.databases = databases;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_database, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        DatabaseEntity db = databases.get(position);
        holder.name.setText(db.name);
        holder.itemView.setOnClickListener(v -> listener.onItemClick(db));
    }

    @Override
    public int getItemCount() {
        return databases.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name;
        ViewHolder(View v) {
            super(v);
            name = v.findViewById(R.id.txtName);
        }
    }
}
