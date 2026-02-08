package com.example.laze.adapter;

import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.example.laze.R;
import com.example.laze.model.ScannedItem;

import java.util.List;

import your.package.R;
import your.package.model.ScannedItem;
public class ScannedItemAdapter extends RecyclerView.Adapter<ScannedItemAdapter.VH> {
    public interface OnDeleteClick{
        void onDelete(int position);
    }
    private final List<ScannedItem> data;
    private final OnDeleteClick onDeleteClick;
    public ScannedItemAdapter(List<ScannedItem> data, OnDeleteClick onDeleteClick){
        this.data = data;
        this.onDeleteClick = onDeleteClick;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_scanned_row, parent, false);
        return new VH(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position){
        ScannedItem item = data.get(position);
        holder.tvRowText.setText(item.getField3() + " - " + item.getField4());

        holder.btnDelete.setOnClickListener(v -> {
           if (onDeleteClick != null){
               onDeleteClick.onDelete(holder.getAdapterPosition());
           }
        });
    }

    @Override
    public int getItemCount(){
        return data.size();
    }

    static class VH extends RecyclerView.ViewHolder{
        TextView tvRowText;
        Button btnDelete;
        public VH(@NonNull View itemView){
            super(itemView);
            tvRowText = itemView.findViewById(R.id.tvRowText);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}

