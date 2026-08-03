package com.example.assessment1final;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class RVAdapter extends RecyclerView.Adapter<RVAdapter.ViewHolder> {

    private List<String> items;
    private int type;
    private List<Integer> image;
    private LayoutInflater inflate;
    private ItemClickListener clicklist;

    public RVAdapter(Context context, int type, List<String> data, List<Integer> mPic) {
        this.inflate = LayoutInflater.from(context);
        this.type = type;
        this.items = data;
        this.image = mPic;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = inflate.inflate(R.layout.row_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String vehicle = items.get(position);
        holder.myImageView.setImageResource(image.get(position));
        holder.myTextView.setText(vehicle);
    }

    @Override
    public int getItemCount() {return items.size();}

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        TextView myTextView;
        ImageView myImageView;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            myImageView  = itemView.findViewById(R.id.imageView);
            myTextView = itemView.findViewById(R.id.textView);
            itemView.setOnClickListener(this);
        }
        @Override
        public void onClick(View view) {
            if (clicklist != null)
                clicklist.onItemClick(view, getAdapterPosition());
        }
    }
    public void setClickListener(ItemClickListener itemClickListener) {
        this.clicklist = itemClickListener;
    }

    int getPicture(int id) {return image.get(id);}
    int gettype() {return type;}

    public interface ItemClickListener { void onItemClick(View view, int position);}
}

